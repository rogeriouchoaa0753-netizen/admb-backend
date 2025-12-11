# Guia de Deploy no Render

Este guia explica como fazer o deploy do servidor Ktor no Render.

## Pré-requisitos

1. Conta no Render (gratuita): https://render.com
2. Conta no GitHub, GitLab ou Bitbucket
3. Repositório Git com o código do backend

## Passo a Passo

### 1. Preparar o Repositório Git

Se ainda não tiver um repositório Git:

```bash
cd backend
git init
git add .
git commit -m "Initial commit - Backend Ktor"
```

### 2. Criar Repositório no GitHub/GitLab/Bitbucket

1. Crie um novo repositório no GitHub (ou GitLab/Bitbucket)
2. Siga as instruções para fazer push do código:
   ```bash
   git remote add origin https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git
   git branch -M main
   git push -u origin main
   ```

### 3. Criar Serviço Web no Render

1. Acesse https://dashboard.render.com
2. Clique em **"New +"** → **"Web Service"**
3. Conecte seu repositório (GitHub/GitLab/Bitbucket)
4. Selecione o repositório do backend

### 4. Configurar o Serviço

Preencha os seguintes campos:

- **Name**: `admb-backend` (ou o nome que preferir)
- **Region**: Escolha a região mais próxima (ex: `Oregon (US West)`)
- **Branch**: `main` (ou a branch que você usa)
- **Root Directory**: `backend` (se o backend estiver em uma subpasta)
- **Runtime**: `Docker`
- **Dockerfile Path**: `backend/Dockerfile` (ou apenas `Dockerfile` se já estiver na raiz do backend)
- **Instance Type**: `Free` (para começar)

### 5. Variáveis de Ambiente (Opcional)

Se precisar de variáveis de ambiente (como chaves de API, URLs de banco de dados, etc.):

1. Na seção **"Environment"**, clique em **"Add Environment Variable"**
2. Adicione as variáveis necessárias

**Importante**: O Render define automaticamente a variável `PORT`. O `application.yaml` já está configurado para usar essa variável.

### 6. Deploy

1. Clique em **"Create Web Service"**
2. O Render começará a fazer o build e deploy automaticamente
3. Aguarde alguns minutos enquanto o Docker constrói a imagem e inicia o serviço

### 7. Verificar o Deploy

1. Após o deploy, você verá uma URL como: `https://admb-backend.onrender.com`
2. Teste acessando: `https://admb-backend.onrender.com/`
3. Você deve ver: "Hello World! API ADMB está funcionando!"

## Atualizar o App Android

Depois do deploy, atualize a URL base no `RetrofitClient.kt`:

```kotlin
// Trocar de:
private const val BASE_URL = "http://10.0.2.2:8080/api/"

// Para:
private const val BASE_URL = "https://admb-backend.onrender.com/api/"
```

## Troubleshooting

### Erro de Build

- Verifique se o Dockerfile está correto
- Verifique os logs no Render Dashboard → Logs

### Erro de Porta

- O Render define automaticamente a variável `PORT`
- Certifique-se de que o `application.yaml` está usando `${PORT:8080}`

### Timeout no Free Tier

- O plano gratuito do Render "suspende" o serviço após 15 minutos de inatividade
- A primeira requisição após a suspensão pode demorar ~30 segundos para "acordar"
- Para produção, considere o plano pago

## Próximos Passos

1. Configurar domínio personalizado (opcional)
2. Adicionar SSL/HTTPS (já incluído no Render)
3. Configurar banco de dados PostgreSQL no Render (se necessário)
4. Configurar variáveis de ambiente para produção

## Links Úteis

- Render Dashboard: https://dashboard.render.com
- Documentação Render: https://render.com/docs
- Status do Render: https://status.render.com

