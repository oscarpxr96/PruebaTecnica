# PruebaTecnica

Descripción del proyecto.
Se realiza automatizacion de pruebas del flujo e2e de la compra de un elemento en la pagina https://www.saucedemo.com/ 
esta automatizacion se realizo bajo el patron de diseño ScreenPlay con serenityBDD, Selenium y Java, la automatizacion
tiene como prerequisitos contar con:
    1. java 21
    2. gradle 9.3.0
para ejecutar la autoamtizacion desde la consola se debe ejecutar el comando ./gradlew clean test
posterios a la ejecucion del comando la automatizacion inicializa el webdriver con la apgina en incognito y maximizado como se definio en el archivo src/test/resources/serenity.conf ,
donde ejecutara los pasos mencionados y validaciones mencionados en el archivo src/test/resources/features/flujoE2Ecompra.feature , se realizan unas validaciones mas a detalle
que aseguran la integridad de la automatizacion, estas se puede verificar en el archivo src/test/java/org/example/stepdefinitions/FlujoE2ECompraStepDefinition.java , finalmente
si cuenta con la automatizacion en su dispositivo local y quiere ejecutar la automatizacion desde su IDE puede realizarlo desde el comando ./gradlew clean test o desde el runner
que se encuentra en src/test/java/org/example/runners/FlujoE2EComprasRunner.java

despues de ejcutada la prueba se puede ver el reporte en consola o el archivo generado en target/site/serenity/index.html

para mayor informacion comuniquese con el lider de automatizacion del area 

