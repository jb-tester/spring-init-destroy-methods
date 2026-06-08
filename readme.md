## Beans init-destroy methods in the Spring Debugger beans information details

1. `@PostConstruct`/`@PreDestroy` methods are not displayed as bean init/destroy methods:
   https://youtrack.jetbrains.com/issue/IDEA-390284
2. implicit destroy methods (inferred public, no-arg methods named 'close' or 'shutdown'.) are not shown:
   https://youtrack.jetbrains.com/issue/IDEA-390286
3. init/destroy methods from InitializingBean/DisposableBean are not shown in bean details:
   https://youtrack.jetbrains.com/issue/IDEA-390287


Also:

4. If the default init/destroy methods are defined in xml, they are not detected for the scanned components:
   https://youtrack.jetbrains.com/issue/IDEA-174563
5. The private init/destroy methods are shown as not used:
   https://youtrack.jetbrains.com/issue/IDEA-390290