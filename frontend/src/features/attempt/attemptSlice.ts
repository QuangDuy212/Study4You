import { createSlice } from '@reduxjs/toolkit'
import type { PayloadAction } from '@reduxjs/toolkit'
import type { Answer } from '@/types'

interface AttemptState {
  attemptId: string | null
  testId: string | null
  answers: Record<string, Answer>
  currentQuestionIndex: number
  timeRemaining: number
  isSubmitting: boolean
}

const initialState: AttemptState = {
  attemptId: null,
  testId: null,
  answers: {},
  currentQuestionIndex: 0,
  timeRemaining: 0,
  isSubmitting: false,
}

const attemptSlice = createSlice({
  name: 'attempt',
  initialState,
  reducers: {
    startAttempt: (state, action: PayloadAction<{ attemptId: string; testId: string; duration: number }>) => {
      state.attemptId = action.payload.attemptId
      state.testId = action.payload.testId
      state.timeRemaining = action.payload.duration * 60
      state.answers = {}
      state.currentQuestionIndex = 0
      state.isSubmitting = false
    },
    setAnswer: (state, action: PayloadAction<Answer>) => {
      state.answers[action.payload.questionId] = action.payload
    },
    toggleFlag: (state, action: PayloadAction<string>) => {
      const answer = state.answers[action.payload]
      if (answer) {
        answer.isFlagged = !answer.isFlagged
      } else {
        state.answers[action.payload] = {
          questionId: action.payload,
          answer: '',
          isFlagged: true,
        }
      }
    },
    setCurrentQuestion: (state, action: PayloadAction<number>) => {
      state.currentQuestionIndex = action.payload
    },
    decrementTime: (state) => {
      if (state.timeRemaining > 0) {
        state.timeRemaining -= 1
      }
    },
    setSubmitting: (state, action: PayloadAction<boolean>) => {
      state.isSubmitting = action.payload
    },
    resetAttempt: () => initialState,
  },
})

export const {
  startAttempt,
  setAnswer,
  toggleFlag,
  setCurrentQuestion,
  decrementTime,
  setSubmitting,
  resetAttempt,
} = attemptSlice.actions
export default attemptSlice.reducer
