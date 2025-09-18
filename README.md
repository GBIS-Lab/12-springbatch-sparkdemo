commande :
 & 'C:\apache-maven-3.9.9\bin\mvn.cmd' spring-boot:run "-Dspring-boot.run.jvmArguments=--add-opens=java.base/sun.nio.ch=ALL-UNNAMED --add-opens=java.base/java.lang=ALL-UNNAMED --add-exports=java.base/javax.security.auth=ALL-UNNAMED --enable-native-access=ALL-UNNAMED"

lancement : http://localhost:8080/batch/start
verification en base H2 : http://localhost:8080/h2-console
    Setting Name : Generic H2 (Embedded)
    Driver Class : org.h2.Driver
    JDBC URL : jdbc:h2:mem:testdb
    User Name : sa
    Password : [vide]

SELECT * FROM PERSONNE 
