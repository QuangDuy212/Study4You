import { useAppSelector, useAppDispatch } from '@/app/hooks'
import { toggleTheme, setColorTheme } from '@/features/ui/uiSlice'
import { logout } from '@/features/auth/authSlice'
import { Button } from '@/components/ui/button'
import { Moon, Sun, LogOut } from 'lucide-react'
import { motion } from 'framer-motion'

export function Header() {
  const dispatch = useAppDispatch()
  const { theme, colorTheme } = useAppSelector((state) => state.ui)
  const { user } = useAppSelector((state) => state.auth)

  const colorThemes: Array<{ name: string; value: 'blue' | 'purple' | 'emerald' | 'orange' }> = [
    { name: 'Blue', value: 'blue' },
    { name: 'Purple', value: 'purple' },
    { name: 'Emerald', value: 'emerald' },
    { name: 'Orange', value: 'orange' },
  ]

  return (
    <header className="sticky top-0 z-50 w-full border-b bg-background/95 backdrop-blur supports-[backdrop-filter]:bg-background/60">
      <div className="container flex h-16 items-center justify-between">
        <motion.div
          initial={{ opacity: 0, x: -20 }}
          animate={{ opacity: 1, x: 0 }}
          className="flex items-center gap-2"
        >
          <div className="flex h-10 w-10 items-center justify-center rounded-lg bg-gradient-to-br from-primary to-primary/60">
            <span className="text-xl font-bold text-white">S4Y</span>
          </div>
          <span className="text-xl font-bold">Study4You</span>
        </motion.div>

        <div className="flex items-center gap-4">
          {/* Theme Color Selector */}
          <div className="flex gap-2">
            {colorThemes.map((ct) => (
              <button
                key={ct.value}
                onClick={() => dispatch(setColorTheme(ct.value))}
                className={`h-6 w-6 rounded-full border-2 transition-all hover:scale-110 ${
                  colorTheme === ct.value ? 'ring-2 ring-offset-2 ring-primary' : ''
                }`}
                style={{
                  backgroundColor:
                    ct.value === 'blue'
                      ? 'hsl(221.2 83.2% 53.3%)'
                      : ct.value === 'purple'
                      ? 'hsl(271.5 81.3% 55.9%)'
                      : ct.value === 'emerald'
                      ? 'hsl(160 84.1% 39.4%)'
                      : 'hsl(24.6 95% 53.1%)',
                }}
                title={ct.name}
              />
            ))}
          </div>

          {/* Dark Mode Toggle */}
          <Button
            variant="ghost"
            size="icon"
            onClick={() => dispatch(toggleTheme())}
          >
            {theme === 'light' ? (
              <Moon className="h-5 w-5" />
            ) : (
              <Sun className="h-5 w-5" />
            )}
          </Button>

          {/* User Info */}
          {user && (
            <>
              <div className="flex items-center gap-2">
                <div className="h-8 w-8 rounded-full bg-gradient-to-br from-primary to-primary/60 flex items-center justify-center text-white font-semibold">
                  {user.name.charAt(0).toUpperCase()}
                </div>
                <span className="text-sm font-medium hidden md:block">{user.name}</span>
              </div>
              <Button
                variant="ghost"
                size="icon"
                onClick={() => dispatch(logout())}
              >
                <LogOut className="h-5 w-5" />
              </Button>
            </>
          )}
        </div>
      </div>
    </header>
  )
}
