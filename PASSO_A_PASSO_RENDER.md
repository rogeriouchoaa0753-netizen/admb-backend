# 🚀 Passo a Passo - Deploy no Render

## ✅ Pré-requisitos Concluídos
- ✅ Conta Render reativada (faturas pagas)
- ✅ Arquivos de deploy criados (Dockerfile, etc.)

---

## 📋 Passo 1: Preparar o Repositório Git

### 1.1 Inicializar Git no projeto backend

Abra o terminal no diretório `backend` e execute:

```bash
cd C:\Users\EDUARDO\Documents\ADMB\backend
git init
```

### 1.2 Criar arquivo .gitignore (se não existir)

Crie um arquivo `.gitignore` na pasta `backend` com:

```
build/
.gradle/
.idea/
*.iml
*.log
.DS_Store
local.properties
gradlew.bat
```

### 1.3 Adicionar e commitar os arquivos

```bash
git add .
git commit -m "Backend Ktor preparado para deploy no Render"
```

---

## 📋 Passo 2: Criar Repositório no GitHub

### 2.1 Criar novo repositório

1. Acesse https://github.com
2. Clique no botão **"+"** (canto superior direito) → **"New repository"**
3. Preencha:
   - **Repository name**: `admb-backend` (ou outro nome)
   - **Description**: "Backend Ktor para aplicativo ADMB"
   - **Visibility**: Escolha **Private** ou **Public**
   - **NÃO** marque "Add a README file" (já temos arquivos)
4. Clique em **"Create repository"**

### 2.2 Conectar e fazer push

No terminal, execute (substitua `SEU_USUARIO` pelo seu usuário do GitHub):

```bash
git remote add origin https://github.com/SEU_USUARIO/admb-backend.git
git branch -M main
git push -u origin main
```

**Se pedir autenticação:**
- Use um **Personal Access Token** (não sua senha)
- Para criar: GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic) → Generate new token
- Dê permissão de `repo`

---

## 📋 Passo 3: Deletar Serviços Antigos no Render (Opcional)

Se não vai mais usar os serviços antigos:

1. Acesse https://dashboard.render.com
2. Na lista de serviços, encontre:
   - `plataforma-mb-db`
   - `Plataforma-Mb`
3. Clique nos três pontos (⋯) ao lado de cada serviço
4. Selecione **"Delete"** ou **"Deletar"**
5. Confirme a exclusão

**⚠️ Atenção:** Se o `plataforma-mb-db` for PostgreSQL e você quiser usar no futuro, pode manter ele.

---

## 📋 Passo 4: Criar Novo Serviço Web no Render

### 4.1 Iniciar criação do serviço

1. No dashboard do Render, clique em **"+ Novo"** (canto superior direito)
2. Selecione **"Web Service"**

### 4.2 Conectar repositório

1. Se for a primeira vez, conecte sua conta GitHub:
   - Clique em **"Connect account"** ou **"Conectar conta"**
   - Autorize o Render a acessar seus repositórios
2. Selecione o repositório: **`admb-backend`** (ou o nome que você criou)
3. Clique em **"Connect"** ou **"Conectar"**

### 4.3 Configurar o serviço

Preencha os campos:

- **Name**: `admb-backend` (ou outro nome)
- **Region**: Escolha a região mais próxima (ex: `Oregon (US West)` ou `São Paulo (Brazil)` se disponível)
- **Branch**: `main` (ou `master` se for o caso)
- **Root Directory**: `backend` (se o backend estiver em subpasta) **OU deixe vazio** se o Dockerfile estiver na raiz do repositório
- **Runtime**: Selecione **`Docker`**
- **Dockerfile Path**: 
  - Se o backend está em subpasta: `backend/Dockerfile`
  - Se o backend está na raiz: `Dockerfile`
- **Instance Type**: Selecione **`Free`** (para começar)

### 4.4 Variáveis de Ambiente (Opcional)

Por enquanto, não precisa adicionar variáveis. O Render define automaticamente a variável `PORT`.

Se precisar adicionar depois:
- Clique em **"Add Environment Variable"**
- Adicione variáveis como: `DATABASE_URL`, `JWT_SECRET`, etc.

### 4.5 Criar o serviço

1. Clique em **"Create Web Service"** ou **"Criar Serviço Web"**
2. O Render começará a fazer o build automaticamente

---

## 📋 Passo 5: Aguardar o Deploy

### 5.1 Monitorar o build

1. Você verá os logs do build em tempo real
2. O processo pode levar 5-10 minutos na primeira vez
3. Você verá mensagens como:
   ```
   Building Docker image...
   Running: docker build...
   Starting container...
   ```

### 5.2 Verificar se funcionou

Quando o deploy terminar, você verá:
- ✅ Status: **"Live"** (verde)
- Uma URL como: `https://admb-backend.onrender.com`

### 5.3 Testar a API

1. Clique na URL ou copie e cole no navegador
2. Você deve ver: **"Hello World! API ADMB está funcionando!"**
3. Teste também: `https://seu-app.onrender.com/api/auth/login` (deve retornar erro 405 ou similar, mas significa que está funcionando)

---

## 📋 Passo 6: Atualizar o App Android

### 6.1 Atualizar a URL base

Abra o arquivo: `app/src/main/java/com/example/admb/network/RetrofitClient.kt`

Procure por:
```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/api/"
```

Substitua por:
```kotlin
private const val BASE_URL = "https://seu-app.onrender.com/api/"
```

(Substitua `seu-app` pela URL real que o Render gerou)

### 6.2 Testar no app

1. Execute o app Android
2. Tente fazer login ou registro
3. Verifique os logs para confirmar que está conectando ao servidor

---

## 🎉 Pronto!

Seu servidor está no ar 24/7! 🚀

---

## ⚠️ Observações Importantes

### Plano Gratuito do Render

- **Suspensão automática**: Após 15 minutos de inatividade, o serviço "dorme"
- **Primeira requisição**: Pode demorar ~30 segundos para "acordar"
- **Limite de horas**: 750 horas/mês (suficiente para desenvolvimento)

### Para Produção

Se precisar de:
- Sempre ligado (sem suspensão)
- Mais recursos
- Domínio personalizado

Considere fazer upgrade para um plano pago.

---

## 🆘 Troubleshooting

### Erro: "Build failed"

- Verifique os logs no Render Dashboard
- Confirme que o Dockerfile está correto
- Verifique se o `build.gradle.kts` tem o plugin Shadow JAR

### Erro: "Port already in use"

- O Render define automaticamente a variável `PORT`
- Certifique-se de que `application.yaml` usa `${PORT:8080}`

### Serviço não inicia

- Verifique os logs no Render
- Confirme que o JAR foi criado corretamente
- Verifique se a Main Class está correta: `io.ktor.server.netty.EngineMain`

---

## 📞 Próximos Passos

1. ✅ Servidor rodando no Render
2. ⏭️ Conectar banco de dados PostgreSQL (se necessário)
3. ⏭️ Implementar autenticação real com JWT
4. ⏭️ Criar outros endpoints da API
5. ⏭️ Configurar domínio personalizado (opcional)

