Para executar o código nesta pasta, basta abrir um terminal e fazer:

$ mvn compile

e

Terminal 1

$  mvn exec:java -Dexec.mainClass="service.Service" 

Terminal 2

$  mvn exec:java -Dexec.mainClass="service.ServiceBS" 

Terminal 3

$  mvn exec:java -Dexec.mainClass="service.ServiceBS1" 

Terminal 4

$  mvn exec:java -Dexec.mainClass="service.ServiceBS2" 


Para correr as Quatro instâncias, representadas por (Nó Service, Nó Boostrap1, Nó Bootstrap2, Nó Boootstrap3)
