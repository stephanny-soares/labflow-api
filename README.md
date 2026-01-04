# FlowLab — Laboratory Information Support System

FlowLab é um sistema de suporte à fase pré-analítica laboratorial. Ele gerencia a triagem e coleta de amostras biológicas, aplicando regras técnicas (Order of Draw) e fornecendo uma base de consulta técnica para profissionais de saúde.

## Funcionalidades Core

- **Triagem Técnica:** Validação de pré-requisitos clínicos (jejum, medicamentos, restrições) no ato do atendimento.
- **Priorização de Coleta:** Algoritmo que ordena tubos conforme padrões internacionais (CLSI) para evitar contaminação cruzada.
- **Base Consultiva:** Glossário técnico integrado e instruções detalhadas de coleta por exame.
- **Rastreabilidade:** Registro completo de insumos utilizados e intercorrências, garantindo auditoria e compliance.

## Arquitetura e Stack Tecnológica

- **Linguagem:** Java 21 (LTS)
- **Framework:** Spring Boot 3.x
- **Persistência:** Spring Data JPA / Hibernate
- **Banco de Dados:** MySQL (desenvolvimento e produção)
- **Segurança:** Spring Security (OAuth2/JWT)
- **Documentação:** Swagger / OpenAPI 3
- **Mapeamento DTOs:** MapStruct
- **Redução de Boilerplate:** Lombok

O projeto segue uma arquitetura em camadas (Layered Architecture) para manter escalabilidade, organização e fácil manutenção.

## Modelo de Dados (Principais Entidades)

- **Patient:** Dados demográficos e identificação única.
- **LabTest:** Catálogo de exames com mnemônicos e instruções técnicas.
- **CollectionMaterial:** Insumos necessários para coleta (tubos, swabs, frascos).
- **Encounter:** Registro da visita ou jornada do paciente.
- **TestItem:** Instância de execução do exame e status.
- **UsedMaterial:** Rastreabilidade de consumo físico de insumos.
- **AuditLog:** Registro de eventos críticos e alterações (compliance LGPD/GDPR).

## Workflow de Priorização de Coleta

O sistema organiza automaticamente a sequência de tubos conforme padrões internacionais:

1. Hemocultura
2. Citrato de Sódio (Azul)
3. Soro/Ativador de Coágulo (Vermelho/Amarelo)
4. Heparina de Lítio (Verde)
5. EDTA (Roxo)
6. Fluoreto de Sódio (Cinza)

## Configuração e Execução

1. Configure as credenciais do banco em `src/main/resources/application.yml` (DB_URL, DB_USERNAME, DB_PASSWORD).
2. Execute o build: `mvn clean install`.
3. Inicie a aplicação: `mvn spring-boot:run`.
4. Acesse a documentação da API via Swagger: `http://localhost:8084/swagger-ui/index.html`.

---

Desenvolvido por **Stephanny Soares**  

© 2026 FlowLab - Laboratory Excellence Systems
