# MedicConnect

API REST em **Spring Boot 3.5.7** (Java 17) para gestão didática de **Especialidades**, **Médicos** e **Consultas**.  
Persistência **em memória** (DAOs in-memory), **validações** com Jakarta e **rotas REST** organizadas por recurso.

---
INTEGRANTES

Luan Peixoto marins rocha
562258
João Gabriel Ferreira Ribeiro
558541
raphael gomes mancera
562279

## ✔️ Tecnologias
- Java 17 • Spring Boot 3.5.7
- Spring Web • Jakarta Validation
- (Opcional) SpringDoc OpenAPI (Swagger UI)

---

## ▶️ Como rodar

```bash
# executar em modo dev
mvn spring-boot:run

# ou gerar o jar
mvn clean package
java -jar target/medicconnect-0.0.1.jar
Porta: 8080
Context path: /medicconnect
Health check: GET http://localhost:8080/medicconnect/api/health
Swagger (se habilitado): http://localhost:8080/medicconnect/swagger-ui/index.html

src/main/resources/application.properties

server.port=8080
server.servlet.context-path=/medicconnect
spring.main.banner-mode=off

📁 Estrutura (resumo)
src/main/java/br/com/fiap/medicconnect
├─ MedicconnectApplication.java
├─ api/                # Controllers REST
│  ├─ HealthController.java
│  ├─ EspecialidadeController.java
│  ├─ MedicoController.java
│  └─ ConsultaController.java
├─ model/              # Entidades (POJOs)
│  ├─ Especialidade.java
│  ├─ Medico.java
│  └─ Consulta.java
├─ dto/                # DTOs de entrada/saída
│  ├─ EspecialidadeCreateDTO.java / EspecialidadeUpdateDTO.java
│  ├─ MedicoCreateDTO.java        / MedicoUpdateDTO.java
│  └─ ConsultaCreateDTO.java      / ConsultaUpdateDTO.java
├─ dao/                # DAOs in-memory (simulação de DB)
│  ├─ InMemoryDao.java
│  ├─ EspecialidadeDao.java
│  ├─ MedicoDao.java
│  └─ ConsultaDao.java
└─ exception/          # Tratamento global de erros/validações
   └─ GlobalExceptionHandler.java

🔌 Endpoints
Health
Método	Rota	Descrição
GET	/api/health	Status da API.
Especialidades
Método	Rota	Corpo (JSON)	Retornos
GET	/api/especialidades	—	200
GET	/api/especialidades/{id}	—	200/404
POST	/api/especialidades	{ "nome": "Cardiologia" }	201
PUT	/api/especialidades/{id}	{ "nome": "Clínica Geral" }	200/404
DELETE	/api/especialidades/{id}	—	204/404
Médicos
Método	Rota	Corpo (JSON)	Retornos
GET	/api/medicos	—	200
GET	/api/medicos/{id}	—	200/404
POST	/api/medicos	{ "nome":"Ana", "crm":"12345", "especialidadeId":1 }	201
PUT	/api/medicos/{id}	{ "nome":"Ana", "crm":"99999", "especialidadeId":1 }	200/404
DELETE	/api/medicos/{id}	—	204/404
Consultas
Método	Rota	Corpo (JSON)	Retornos
GET	/api/consultas	—	200
GET	/api/consultas/{id}	—	200/404
POST	/api/consultas	{ "medicoId":1, "paciente":"João", "data":"2030-01-10" }	201
PUT	/api/consultas/{id}	{ "medicoId":1, "paciente":"João", "data":"2030-01-15" }	200/404
DELETE	/api/consultas/{id}	—	204/404

Observação: medicoId e especialidadeId devem existir — senão retorna 404.

🧾 Validações (principais)

Especialidade: nome obrigatório (2..80).

Médico: nome (3..120), crm (3..20), especialidadeId obrigatório.

Consulta: medicoId e paciente obrigatórios; data no presente/futuro.

Erros de validação retornam 400 Bad Request com detalhes por campo.

🧪 Teste rápido (cURL)
# criar especialidade
curl -X POST http://localhost:8080/medicconnect/api/especialidades \
  -H "Content-Type: application/json" \
  -d '{"nome":"Cardiologia"}'

# criar médico (ajuste o ID da especialidade)
curl -X POST http://localhost:8080/medicconnect/api/medicos \
  -H "Content-Type: application/json" \
  -d '{"nome":"Dra. Ana","crm":"12345","especialidadeId":1}'

# criar consulta (ajuste o ID do médico)
curl -X POST http://localhost:8080/medicconnect/api/consultas \
  -H "Content-Type: application/json" \
  -d '{"medicoId":1,"paciente":"João","data":"2030-01-10"}'

🔐 Códigos de status

200 OK sucesso de leitura/atualização

201 Created recurso criado

204 No Content removido

400 Bad Request falha de validação

404 Not Found não encontrado

📌 Limitações & próximos passos

Persistência em memória (dados somem ao reiniciar).

Sem paginação/filtros.

Próximos passos: JPA + H2/Oracle, paginação, autenticação (JWT) e testes de integração.