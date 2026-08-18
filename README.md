## Requisitos

- java e maven
```bash
sudo apt install -y default-jdk maven
```

## Rodar
- Compilar
```
mvn clean compile
```
- Executar
```
mvn exec:java -Dexec.mainClass="br.edu.projeto1.App"
```
## Considerações
- A forma de execução se justifica pela Main estar em App.java
- Recomenda-se usar a extensão SQLite Viewer no vscode
- Renomeie a pasta do git clone para projeto-1
