import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import { useAppDispatch, useAppSelector } from '@/app/hooks'
import { startAttempt, setAnswer, toggleFlag, setCurrentQuestion, decrementTime } from '@/features/attempt/attemptSlice'
import { Button } from '@/components/ui/button'
import { Card } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { Progress } from '@/components/ui/progress'
import { motion, AnimatePresence } from 'framer-motion'
import {
  ChevronLeft,
  ChevronRight,
  Flag,
  Volume2,
  Clock,
  CheckCircle2,
  Circle,
  AlertCircle,
} from 'lucide-react'
import { formatTime } from '@/lib/utils'
import type { Question } from '@/types'

export function TestTakingPage() {
  const { testId } = useParams<{ testId: string }>()
  const navigate = useNavigate()
  const dispatch = useAppDispatch()
  const { answers, currentQuestionIndex, timeRemaining } = useAppSelector((state) => state.attempt)

  // Mock test data - will be replaced with API call
  const [test] = useState({
    id: testId,
    title: 'TOEIC Full Practice Test 1',
    duration: 120,
    parts: [
      {
        id: 'part1',
        partNumber: 1,
        title: 'Photographs',
        description: 'Listen and choose the best description',
        questions: Array.from({ length: 10 }, (_, i) => ({
          id: `q${i + 1}`,
          partId: 'part1',
          questionNumber: i + 1,
          type: 'multiple-choice' as const,
          content: `Question ${i + 1}: Look at the photograph and listen to the audio.`,
          audioUrl: '/audio/sample.mp3',
          imageUrl: `https://picsum.photos/seed/${i}/600/400`,
          options: ['Option A', 'Option B', 'Option C', 'Option D'],
        })),
      },
      {
        id: 'part2',
        partNumber: 2,
        title: 'Question-Response',
        description: 'Listen to questions and choose the best response',
        questions: Array.from({ length: 10 }, (_, i) => ({
          id: `q${i + 11}`,
          partId: 'part2',
          questionNumber: i + 11,
          type: 'multiple-choice' as const,
          content: `Question ${i + 11}: Listen to the question.`,
          audioUrl: '/audio/sample.mp3',
          options: ['Option A', 'Option B', 'Option C'],
        })),
      },
    ],
  })

  const allQuestions: Question[] = test.parts.flatMap((part) => part.questions)
  const currentQuestion = allQuestions[currentQuestionIndex]
  const currentAnswer = answers[currentQuestion?.id]

  useEffect(() => {
    // Initialize attempt
    dispatch(
      startAttempt({
        attemptId: `attempt-${Date.now()}`,
        testId: testId!,
        duration: test.duration,
      })
    )
  }, [testId, test.duration, dispatch])

  useEffect(() => {
    // Timer countdown
    const timer = setInterval(() => {
      dispatch(decrementTime())
    }, 1000)

    return () => clearInterval(timer)
  }, [dispatch])

  useEffect(() => {
    // Auto-submit when time runs out
    if (timeRemaining === 0) {
      handleSubmit()
    }
  }, [timeRemaining])

  const handleAnswerSelect = (answer: string) => {
    dispatch(
      setAnswer({
        questionId: currentQuestion.id,
        answer,
        isFlagged: currentAnswer?.isFlagged || false,
      })
    )
  }

  const handleNext = () => {
    if (currentQuestionIndex < allQuestions.length - 1) {
      dispatch(setCurrentQuestion(currentQuestionIndex + 1))
    }
  }

  const handlePrevious = () => {
    if (currentQuestionIndex > 0) {
      dispatch(setCurrentQuestion(currentQuestionIndex - 1))
    }
  }

  const handleQuestionNavigate = (index: number) => {
    dispatch(setCurrentQuestion(index))
  }

  const handleToggleFlag = () => {
    dispatch(toggleFlag(currentQuestion.id))
  }

  const handleSubmit = () => {
    // Will implement submission logic
    navigate('/results/1')
  }

  const getQuestionStatus = (questionId: string) => {
    const answer = answers[questionId]
    if (!answer || !answer.answer) return 'unanswered'
    if (answer.isFlagged) return 'flagged'
    return 'answered'
  }

  const progress = ((currentQuestionIndex + 1) / allQuestions.length) * 100

  return (
    <div className="min-h-screen bg-background">
      {/* Top Bar */}
      <div className="sticky top-0 z-50 border-b bg-background/95 backdrop-blur">
        <div className="container mx-auto px-4 py-3">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-4">
              <h2 className="font-semibold">{test.title}</h2>
              <Badge variant="outline">
                Question {currentQuestionIndex + 1} / {allQuestions.length}
              </Badge>
            </div>

            <div className="flex items-center gap-4">
              {currentQuestion.audioUrl && (
                <Button variant="outline" size="sm">
                  <Volume2 className="h-4 w-4 mr-2" />
                  Play Audio
                </Button>
              )}

              <div className="flex items-center gap-2 text-lg font-semibold">
                <Clock className="h-5 w-5" />
                <span className={timeRemaining < 300 ? 'text-destructive' : ''}>
                  {formatTime(timeRemaining)}
                </span>
              </div>

              <Button variant="destructive" onClick={handleSubmit}>
                Submit Test
              </Button>
            </div>
          </div>
          <Progress value={progress} className="mt-2" />
        </div>
      </div>

      <div className="container mx-auto p-4">
        <div className="grid lg:grid-cols-[1fr_300px] gap-6">
          {/* Main Content */}
          <div className="space-y-6">
            {/* Question Content */}
            <AnimatePresence mode="wait">
              <motion.div
                key={currentQuestion.id}
                initial={{ opacity: 0, x: 20 }}
                animate={{ opacity: 1, x: 0 }}
                exit={{ opacity: 0, x: -20 }}
                transition={{ duration: 0.2 }}
              >
                <Card className="p-6">
                  <div className="space-y-6">
                    {/* Part Header */}
                    <div className="flex items-center justify-between">
                      <div>
                        <Badge>
                          Part {test.parts.find((p) => p.id === currentQuestion.partId)?.partNumber}
                        </Badge>
                        <h3 className="text-lg font-semibold mt-2">
                          {test.parts.find((p) => p.id === currentQuestion.partId)?.title}
                        </h3>
                      </div>
                      <Button
                        variant={currentAnswer?.isFlagged ? 'default' : 'outline'}
                        size="sm"
                        onClick={handleToggleFlag}
                      >
                        <Flag className="h-4 w-4 mr-2" />
                        {currentAnswer?.isFlagged ? 'Flagged' : 'Flag'}
                      </Button>
                    </div>

                    {/* Image */}
                    {currentQuestion.imageUrl && (
                      <div className="rounded-lg overflow-hidden border">
                        <img
                          src={currentQuestion.imageUrl}
                          alt={`Question ${currentQuestion.questionNumber}`}
                          className="w-full h-auto"
                        />
                      </div>
                    )}

                    {/* Question Text */}
                    <div className="prose max-w-none">
                      <p className="text-lg">{currentQuestion.content}</p>
                    </div>

                    {/* Answer Options */}
                    {currentQuestion.options && (
                      <div className="space-y-3">
                        {currentQuestion.options.map((option, index) => {
                          const optionLetter = String.fromCharCode(65 + index)
                          const isSelected = currentAnswer?.answer === option

                          return (
                            <motion.button
                              key={option}
                              whileHover={{ scale: 1.01 }}
                              whileTap={{ scale: 0.99 }}
                              onClick={() => handleAnswerSelect(option)}
                              className={`w-full p-4 rounded-lg border-2 text-left transition-all ${
                                isSelected
                                  ? 'border-primary bg-primary/10'
                                  : 'border-border hover:border-primary/50 hover:bg-accent'
                              }`}
                            >
                              <div className="flex items-center gap-3">
                                <div
                                  className={`flex h-8 w-8 items-center justify-center rounded-full border-2 font-semibold ${
                                    isSelected
                                      ? 'border-primary bg-primary text-white'
                                      : 'border-muted-foreground'
                                  }`}
                                >
                                  {optionLetter}
                                </div>
                                <span className="flex-1">{option}</span>
                                {isSelected && <CheckCircle2 className="h-5 w-5 text-primary" />}
                              </div>
                            </motion.button>
                          )
                        })}
                      </div>
                    )}
                  </div>
                </Card>
              </motion.div>
            </AnimatePresence>

            {/* Navigation */}
            <div className="flex items-center justify-between">
              <Button
                variant="outline"
                onClick={handlePrevious}
                disabled={currentQuestionIndex === 0}
              >
                <ChevronLeft className="h-4 w-4 mr-2" />
                Previous
              </Button>

              <Button
                onClick={handleNext}
                disabled={currentQuestionIndex === allQuestions.length - 1}
              >
                Next
                <ChevronRight className="h-4 w-4 ml-2" />
              </Button>
            </div>
          </div>

          {/* Question Navigator */}
          <div className="lg:sticky lg:top-24 h-fit">
            <Card className="p-4">
              <h3 className="font-semibold mb-4">Question Navigator</h3>
              <div className="space-y-4">
                {test.parts.map((part) => (
                  <div key={part.id}>
                    <p className="text-sm font-medium mb-2">
                      Part {part.partNumber}: {part.title}
                    </p>
                    <div className="grid grid-cols-5 gap-2">
                      {part.questions.map((q) => {
                        const globalIndex = allQuestions.findIndex((aq) => aq.id === q.id)
                        const status = getQuestionStatus(q.id)

                        return (
                          <button
                            key={q.id}
                            onClick={() => handleQuestionNavigate(globalIndex)}
                            className={`h-10 w-10 rounded-md border-2 font-medium transition-all hover:scale-110 ${
                              globalIndex === currentQuestionIndex
                                ? 'border-primary bg-primary text-white'
                                : status === 'answered'
                                ? 'border-emerald-500 bg-emerald-500/10 text-emerald-700'
                                : status === 'flagged'
                                ? 'border-orange-500 bg-orange-500/10 text-orange-700'
                                : 'border-muted-foreground/30 hover:border-primary'
                            }`}
                          >
                            {q.questionNumber}
                          </button>
                        )
                      })}
                    </div>
                  </div>
                ))}
              </div>

              {/* Legend */}
              <div className="mt-6 space-y-2 text-sm">
                <div className="flex items-center gap-2">
                  <CheckCircle2 className="h-4 w-4 text-emerald-500" />
                  <span>Answered</span>
                </div>
                <div className="flex items-center gap-2">
                  <AlertCircle className="h-4 w-4 text-orange-500" />
                  <span>Flagged</span>
                </div>
                <div className="flex items-center gap-2">
                  <Circle className="h-4 w-4 text-muted-foreground" />
                  <span>Not answered</span>
                </div>
              </div>
            </Card>
          </div>
        </div>
      </div>
    </div>
  )
}
