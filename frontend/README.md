# Study4You - English Test Platform

A modern, full-featured English test practice platform built with React, TypeScript, and premium UI/UX design.

## 🚀 Features

### User Features
- **Authentication**: Secure login/register with JWT
- **Dashboard**: Track progress, view stats, and recent attempts
- **Test Library**: Browse and filter available tests (TOEIC, IELTS style)
- **Test Taking**: Full-featured exam interface with:
  - Timer countdown
  - Question navigator
  - Answer selection with auto-save
  - Flag/bookmark questions
  - Audio player support
  - Image support
  - Progress tracking
- **Results**: Detailed score breakdown with animations
- **Speaking Practice**: Audio recorder with waveform visualization and AI feedback

### Admin Features
- Dashboard with statistics
- Test management (CRUD)
- User management
- Analytics overview

### Design Features
- 🎨 **Multiple Color Themes**: Blue, Purple, Emerald, Orange
- 🌓 **Dark/Light Mode**: Seamless theme switching
- ✨ **Smooth Animations**: Framer Motion powered transitions
- 📱 **Fully Responsive**: Desktop, tablet, and mobile optimized
- 🎯 **Modern UI**: shadcn/ui components with Tailwind CSS
- 🔥 **Premium Aesthetics**: Glassmorphism, gradients, and micro-interactions

## 🛠️ Tech Stack

- **Framework**: React 18+ with TypeScript
- **Build Tool**: Vite
- **State Management**: Redux Toolkit
- **Data Fetching**: TanStack Query (React Query)
- **Routing**: React Router v6
- **UI Components**: shadcn/ui (Radix UI)
- **Styling**: Tailwind CSS
- **Animations**: Framer Motion
- **Icons**: Lucide React
- **HTTP Client**: Axios

## 📦 Installation

1. **Clone the repository**
```bash
git clone <repository-url>
cd frontend
```

2. **Install dependencies**
```bash
npm install
```

3. **Set up environment variables**
```bash
cp .env.example .env
```

Edit `.env` and configure your API base URL:
```env
VITE_API_BASE_URL=http://localhost:8080/api
```

4. **Run development server**
```bash
npm run dev
```

The application will be available at `http://localhost:5173`

## 🏗️ Project Structure

```
src/
├── app/                    # Redux store and React Query setup
│   ├── store.ts
│   ├── hooks.ts
│   └── queryClient.ts
├── components/
│   ├── ui/                # shadcn/ui base components
│   ├── layout/            # Layout components (Header, MainLayout)
│   └── common/            # Shared components (ProtectedRoute)
├── features/              # Feature-based modules
│   ├── auth/             # Authentication slice
│   ├── ui/               # UI state slice
│   └── attempt/          # Test attempt slice
├── pages/                # Page components
│   ├── LoginPage.tsx
│   ├── DashboardPage.tsx
│   ├── TestListPage.tsx
│   ├── TestTakingPage.tsx
│   ├── ResultPage.tsx
│   ├── SpeakingPage.tsx
│   └── AdminDashboardPage.tsx
├── services/             # API services
│   └── api.ts
├── types/                # TypeScript type definitions
│   └── index.ts
├── lib/                  # Utility functions
│   └── utils.ts
└── App.tsx              # Main app component
```

## 🎯 Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build
- `npm run lint` - Run ESLint

## 🎨 Theme Customization

The application supports multiple color themes and dark/light mode. Themes can be switched via the header:

- **Color Themes**: Blue (default), Purple, Emerald, Orange
- **Mode**: Light/Dark toggle

Themes are managed through Redux and applied via CSS custom properties.

## 🔐 Authentication

The app uses JWT-based authentication. The token is stored in localStorage and automatically attached to API requests via Axios interceptors.

Protected routes require authentication, and admin routes require the `admin` role.

## 📱 Responsive Design

The application is fully responsive with breakpoints for:
- Mobile: < 768px
- Tablet: 768px - 1024px
- Desktop: > 1024px

## 🚀 Deployment

1. **Build the application**
```bash
npm run build
```

2. **Preview the build**
```bash
npm run preview
```

3. **Deploy** the `dist` folder to your hosting service (Vercel, Netlify, etc.)

## 🔌 Backend Integration

This frontend is designed to work with a Java Spring Boot backend. Configure the API base URL in your `.env` file.

Expected API endpoints:
- `POST /api/auth/login`
- `POST /api/auth/register`
- `GET /api/auth/me`
- `GET /api/tests`
- `GET /api/tests/:id`
- `POST /api/attempts`
- `POST /api/attempts/:id/submit`
- And more...

## 📄 License

This project is part of a university graduation project.

## 👨‍💻 Author

Built with ❤️ for English learners worldwide.
