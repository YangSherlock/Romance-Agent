# Serendipity’s AI Romance Master – Frontend

A Vue 3 frontend for AI apps featuring two experiences: AI Romance Master and AI Super Agent.

## Features

- 🏠 **Home**: App selection screen to switch between AI apps
- 💕 **AI Romance Master**: Professional relationship counseling and dating advice
- 🤖 **AI Super Agent**: Powerful general-purpose AI assistant for diverse tasks
- ⚡ **Real-time chat**: Streaming responses via SSE (Server-Sent Events)
- 📱 **Responsive design**: Works on desktop and mobile
- 🎨 **Modern UI**: Gradient backgrounds and glassmorphism

## Tech Stack

- **Vue 3** – Progressive JavaScript framework
- **Vue Router** – Official router
- **Axios** – HTTP client
- **Vite** – Modern build tool
- **SSE** – Real-time communication via Server-Sent Events

## Project Structure

```
yu-ai-agent-frontend/
├── public/
├── src/
│   ├── api/
│   │   └── index.js          # API wrapper
│   ├── router/
│   │   └── index.js          # Route configuration
│   ├── views/
│   │   ├── Home.vue          # Home component
│   │   ├── LoveApp.vue       # AI Romance Master page
│   │   └── ManusApp.vue      # AI Super Agent page
│   ├── App.vue               # Root component
│   ├── main.js               # Entry file
│   └── style.css             # Global styles
├── index.html                # HTML template
├── package.json              # Project config
├── vite.config.js            # Vite config
└── README.md                 # Project readme
```

## Setup & Run

### Prerequisites

- Node.js (v16 or later)
- npm or yarn

### Install dependencies

```bash
npm install
```

### Start dev server

```bash
npm run dev
```

The app starts at `http://localhost:3000`.

### Build for production

```bash
npm run build
```

### Preview production build

```bash
npm run preview
```

## Backend API

This project relies on a backend API at: `http://localhost:8123/api`

### API Endpoints

1. **AI Romance Master SSE**
   - Path: `/ai/love_app/chat/sse`
   - Method: GET
   - Params:
     - `message`: User message
     - `chatId`: Chat room ID
   - Return: SSE streaming data

2. **AI Super Agent**
   - Path: `/ai/manus/chat`
   - Method: GET
   - Params:
     - `message`: User message
   - Return: SSE streaming data

## Usage

1. **Open Home**: Start on the app selection screen
2. **Choose App**: Click a card to enter an AI app
3. **Start Chat**: Type your question and press Enter or click Send
4. **Live Response**: AI replies stream in via SSE
5. **Back to Home**: Use the top-left Back button

## Details

### AI Romance Master
- Generates a unique chat ID automatically
- Focused on romance and relationship counseling
- Pink gradient theme
- Real-time streaming experience

### AI Super Agent
- General AI assistant features
- Supports various questions and tasks
- Blue-purple gradient theme
- Real-time streaming experience

### Responsive Design
- Desktop: Sidebar-like layout, wide-screen experience
- Mobile: Vertical layout, touch-optimized
- Adaptive message bubble width
- Optimized input experience

## Browser Support

- Chrome (recommended)
- Firefox
- Safari
- Edge

## License

MIT License

## Author

Yu