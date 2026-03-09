# Gerenciamento de Produção — Frontend

Frontend do sistema de gerenciamento de produção industrial, desenvolvido com **Vue 3**, **Vite** e **Tailwind CSS v4**.

## Pré-requisitos

- [Node.js](https://nodejs.org/) v18 ou superior
- npm (incluído com o Node.js)

## Como rodar

```bash
# 1. Instalar as dependências
npm install

# 2. Iniciar o servidor de desenvolvimento
npm run dev
```

O app estará disponível em `http://localhost:5173` (porta padrão do Vite).

## Scripts disponíveis

| Comando           | Descrição                                |
| ----------------- | ---------------------------------------- |
| `npm run dev`     | Inicia o servidor de desenvolvimento     |
| `npm run build`   | Gera o build de produção em `dist/`      |
| `npm run preview` | Serve o build de produção localmente     |

## Estrutura do projeto

```
src/
├── components/    # Componentes reutilizáveis (DataTable, FormModal, etc.)
├── services/      # Serviços de API (axios)
├── views/         # Páginas da aplicação
├── i18n/          # Internacionalização
├── router/        # Configuração de rotas
└── App.vue        # Componente raiz
```
