import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { Provider } from 'react-redux'
import { QueryClientProvider } from '@tanstack/react-query'
import { ReactQueryDevtools } from '@tanstack/react-query-devtools'
import { store } from './app/store'
import { queryClient } from './app/queryClient'
import { MainLayout } from './components/layout/MainLayout'
import { ProtectedRoute } from './components/common/ProtectedRoute'
import { LoginPage } from './pages/LoginPage'
import { DashboardPage } from './pages/DashboardPage'
import { TestListPage } from './pages/TestListPage'
import { TestTakingPage } from './pages/TestTakingPage'
import { ResultPage } from './pages/ResultPage'
import { SpeakingPage } from './pages/SpeakingPage'
import { AdminDashboardPage } from './pages/AdminDashboardPage'
import './index.css'

function App() {
  return (
    <Provider store={store}>
      <QueryClientProvider client={queryClient}>
        <BrowserRouter>
          <Routes>
            {/* Public Routes */}
            <Route path="/login" element={<LoginPage />} />

            {/* Protected Routes */}
            <Route
              path="/"
              element={
                <ProtectedRoute>
                  <MainLayout>
                    <Navigate to="/dashboard" replace />
                  </MainLayout>
                </ProtectedRoute>
              }
            />

            <Route
              path="/dashboard"
              element={
                <ProtectedRoute>
                  <MainLayout>
                    <DashboardPage />
                  </MainLayout>
                </ProtectedRoute>
              }
            />

            <Route
              path="/tests"
              element={
                <ProtectedRoute>
                  <MainLayout>
                    <TestListPage />
                  </MainLayout>
                </ProtectedRoute>
              }
            />

            <Route
              path="/test/:testId"
              element={
                <ProtectedRoute>
                  <TestTakingPage />
                </ProtectedRoute>
              }
            />

            <Route
              path="/results/:resultId"
              element={
                <ProtectedRoute>
                  <MainLayout>
                    <ResultPage />
                  </MainLayout>
                </ProtectedRoute>
              }
            />

            <Route
              path="/speaking"
              element={
                <ProtectedRoute>
                  <MainLayout>
                    <SpeakingPage />
                  </MainLayout>
                </ProtectedRoute>
              }
            />

            {/* Admin Routes */}
            <Route
              path="/admin"
              element={
                <ProtectedRoute requireAdmin>
                  <MainLayout>
                    <AdminDashboardPage />
                  </MainLayout>
                </ProtectedRoute>
              }
            />
          </Routes>
        </BrowserRouter>
        <ReactQueryDevtools initialIsOpen={false} />
      </QueryClientProvider>
    </Provider>
  )
}

export default App
