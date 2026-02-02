import { createSlice } from '@reduxjs/toolkit'
import type { PayloadAction } from '@reduxjs/toolkit'
import type { Theme, ColorTheme } from '@/types'

interface UiState {
  theme: Theme
  colorTheme: ColorTheme
  sidebarOpen: boolean
}

const initialState: UiState = {
  theme: 'light',
  colorTheme: 'blue',
  sidebarOpen: true,
}

const uiSlice = createSlice({
  name: 'ui',
  initialState,
  reducers: {
    setTheme: (state, action: PayloadAction<Theme>) => {
      state.theme = action.payload
    },
    toggleTheme: (state) => {
      state.theme = state.theme === 'light' ? 'dark' : 'light'
    },
    setColorTheme: (state, action: PayloadAction<ColorTheme>) => {
      state.colorTheme = action.payload
    },
    toggleSidebar: (state) => {
      state.sidebarOpen = !state.sidebarOpen
    },
  },
})

export const { setTheme, toggleTheme, setColorTheme, toggleSidebar } = uiSlice.actions
export default uiSlice.reducer
