import type { ReactNode } from 'react'
import { useEffect } from 'react'
import { useAppSelector } from '@/app/hooks'
import { Header } from './Header'

interface MainLayoutProps {
  children: ReactNode
}

export function MainLayout({ children }: MainLayoutProps) {
  const { theme, colorTheme } = useAppSelector((state) => state.ui)

  useEffect(() => {
    const root = window.document.documentElement
    root.classList.remove('light', 'dark')
    root.classList.add(theme)
    
    // Remove all theme classes
    root.classList.remove('theme-blue', 'theme-purple', 'theme-emerald', 'theme-orange')
    // Add current theme
    root.classList.add(`theme-${colorTheme}`)
  }, [theme, colorTheme])

  return (
    <div className="min-h-screen bg-background">
      <Header />
      <main className="container mx-auto py-6">
        {children}
      </main>
    </div>
  )
}
