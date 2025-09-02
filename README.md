# Simple Controller Interface


## Description

The controllers it's implemented through interfaces. The interface have that a unique class that it implement.

## Watch this example

```java
public class RestController implements IRestController {

    @Override
    public ResponseEntity<List<Number>> hello() {
        return new ResponseEntity<List<Number>>(HttpServletResponse.SC_OK, List.of(1,2,3,4,5));
    }

    @Override
    public ResponseEntity<String> test() {
        return new ResponseEntity<String>(HttpServletResponse.SC_OK, "Mensajeee");
    }
}

@Controller("/api")
public interface IRestController {
    @Path(value = "/rest", contentType = "application/json", method = HttpMethod.GET)
    <T> ResponseEntity<T> hello();

    @Path(value = "/test", contentType = "text/plain", method = HttpMethod.GET)
    <T> ResponseEntity<T> test();
}
```

## Annotations

```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Path {
    String value() default "";

    HttpMethod method();

    String contentType() default "";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE_USE)
public @interface Controller {
    String value() default "";  
}

```

## Initializing servlets

Is used <b>Java Service Provider Interfaces</b> to instanciate class that implemented <b>ServletContainerInitializator</b>

```java
@HandlesTypes(Controller.class)
public class ServletInitializer implements ServletContainerInitializer {

    @Override
    public void onStartup(Set<Class<?>> classes, ServletContext servletContext) throws ServletException {
        
        for (Class<?> clazz: classes) {
            try {
                registerServlet(clazz, servletContext);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    private <T> void registerServlet(final Class<T> clazz, final ServletContext servletContext) throws Exception {

        Controller controller = clazz.getDeclaredAnnotation(Controller.class);
        Class<?>[] contracts = clazz.getInterfaces();
        Method[] methods = clazz.getDeclaredMethods();

        if (contracts.length > 0) {
            throw new ControllerInterfaceException("Una interface de controlador no puede extender otra interfaz");
        }
        
        String controllerValue = controller.value();

        ConfigurationBuilder configurationBuilder = new ConfigurationBuilder();
        configurationBuilder.setUrls(ClasspathHelper.forPackage(clazz.getPackage().getName()));
        Reflections reflections = new Reflections(configurationBuilder);

        // Get all classes that implement the interface
        Set<Class<? extends T>> classes = reflections.getSubTypesOf(clazz);

        if (classes.size() > 1) {
            throw new ControllerInterfaceException("Una interface de controladordebe estar asociada a una única clase");
        }

        // Register each class in servlet
        for (Class<? extends T> classImplements: classes) {
            T instance = classImplements.getConstructor().newInstance();
            RegisterServlet<T> registerServlet = new RegisterServlet<T>(instance);

            // Register servlet
            Dynamic dynamic = servletContext.addServlet(clazz.getSimpleName(), registerServlet);

            // Map methods to paths
            for (Method method: methods) {
                Path path = method.getDeclaredAnnotation(Path.class);
                String pathValue = path.value();
                String controllerAnnounceRegister = String.format("El controlador %s%s ha sido registrado", controllerValue, pathValue);
                dynamic.addMapping(controllerValue + pathValue);
            }
        }
    }
}
```

## Executing servlet

A servlet is executed and reflection access annotations and methods.

```java
public void executeServlet(final HttpServletRequest request, HttpServletResponse response) throws Exception {
    Class<?> clazz = instance.getClass();

    Class<?> clazzInterface = clazz.getInterfaces()[0];
    Method[] classMethods = clazz.getDeclaredMethods();
    Method[] interfaceMethods = clazzInterface.getDeclaredMethods();
    List<Method> interfaceMethodList = List.of(interfaceMethods);
    String requestUri = request.getRequestURI();

    Optional<Method> methodOptional = interfaceMethodList.stream().filter((m) -> {
        Path path = m.getDeclaredAnnotation(Path.class);
        String pathValue = path.value();
        return requestUri.contains(pathValue);
    }).findFirst();

    if (!methodOptional.isPresent()) {
        response.getWriter().println("Este controlador no está implementado");
        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
    }

    Method method = methodOptional.get();
    String requestContentType = request.getContentType();
    Path path = method.getDeclaredAnnotation(Path.class);
    String contentType = path.contentType();
    PrintWriter printWriter = response.getWriter();

    if (requestContentType != null && requestContentType != contentType) {
        response.getWriter().println("El content type no es valido");
        response.setStatus(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
        return;
    }

    HttpMethod pathMethod = path.method();
    T result = (T) method.invoke(instance);

    printWriter.print(result);
    response.setContentType("application/json");
    response.setStatus(HttpServletResponse.SC_OK);
    printWriter.flush();
    printWriter.close();
}
```

## Result with Postman

<img src="images/image.png"/>