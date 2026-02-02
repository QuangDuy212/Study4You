export interface User {
  id: string
  email: string
  name: string
  avatar?: string
  role: 'user' | 'admin'
}

export interface Test {
  id: string
  title: string
  description: string
  duration: number // in minutes
  difficulty: 'easy' | 'medium' | 'hard'
  totalQuestions: number
  parts: Part[]
  createdAt: string
}

export interface Part {
  id: string
  testId: string
  partNumber: number
  title: string
  description: string
  questions: Question[]
}

export interface Question {
  id: string
  partId: string
  questionNumber: number
  type: 'multiple-choice' | 'fill-blank' | 'essay'
  content: string
  imageUrl?: string
  audioUrl?: string
  options?: string[]
  correctAnswer?: string | string[]
}

export interface Answer {
  questionId: string
  answer: string | string[]
  isFlagged: boolean
}

export interface Attempt {
  id: string
  userId: string
  testId: string
  answers: Answer[]
  startedAt: string
  submittedAt?: string
  score?: number
  partScores?: { partId: string; score: number }[]
}

export interface Result {
  id: string
  attemptId: string
  userId: string
  testId: string
  totalScore: number
  correctAnswers: number
  incorrectAnswers: number
  partResults: PartResult[]
  createdAt: string
}

export interface PartResult {
  partId: string
  partNumber: number
  partTitle: string
  score: number
  correctAnswers: number
  totalQuestions: number
}

export type Theme = 'light' | 'dark'
export type ColorTheme = 'blue' | 'purple' | 'emerald' | 'orange'
