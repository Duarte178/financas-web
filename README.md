# 💰 FinançasSmart Web

Site de finanças pessoais feito em **Java 17 + Spring Boot + Thymeleaf**.
Banco de dados H2 embutido — **não precisa de Docker nem PostgreSQL**.

---

## ✅ Pré-requisitos

Apenas o **Java 17** instalado.

Verifique com:
```bash
java -version
```

Se não tiver, baixe em: https://adoptium.net

---

## ▶️ Como rodar

### No terminal (PowerShell):
```powershell
cd financas-web
.\mvnw.cmd spring-boot:run
```

### No VS Code:
1. Abra a pasta `financas-web` no VS Code
2. Instale a extensão **"Extension Pack for Java"** da Microsoft
3. Abra o arquivo `FinancasApplication.java`
4. Clique no botão ▶️ **Run** que aparece acima do `main`

---

## 🌐 Acesso

Após iniciar, abra no navegador:

| Página | URL |
|---|---|
| Dashboard | http://localhost:8080 |
| Nova transação | http://localhost:8080/nova |
| Console do banco | http://localhost:8080/h2-console |

---

## 🗂️ Estrutura do projeto

```
financas-web/
├── src/main/java/com/financas/
│   ├── FinancasApplication.java   ← Inicia o servidor
│   ├── controller/                ← Rotas e lógica das páginas
│   ├── model/                     ← Entidade Transacao
│   ├── repository/                ← Acesso ao banco
│   └── service/                   ← Regras de negócio
│
├── src/main/resources/
│   ├── templates/                 ← HTML (dashboard, form)
│   ├── static/css/                ← Estilo
│   └── application.properties    ← Configurações
│
├── pom.xml                        ← Dependências Maven
└── mvnw.cmd                       ← Maven sem instalação (Windows)
```

---

## 🔧 Funcionalidades

- ✅ Adicionar receitas e despesas
- ✅ Editar e excluir transações
- ✅ Dashboard com resumo financeiro
- ✅ Taxa de poupança calculada automaticamente
- ✅ Gastos agrupados por categoria
- ✅ Banco de dados persistente (salvo em arquivo local)

---

## 📄 Licença

MIT — livre para usar e modificar.
