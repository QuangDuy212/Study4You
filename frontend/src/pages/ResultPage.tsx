import { useParams } from 'react-router-dom'
import { motion } from 'framer-motion'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Badge } from '@/components/ui/badge'
import { Progress } from '@/components/ui/progress'
import { Trophy, Target, CheckCircle2, XCircle, Clock, TrendingUp } from 'lucide-react'

export function ResultPage() {
  const { resultId } = useParams<{ resultId: string }>()

  // Mock data - will be replaced with API call
  const result = {
    id: resultId,
    testName: 'TOEIC Full Practice Test 1',
    totalScore: 850,
    maxScore: 990,
    correctAnswers: 170,
    incorrectAnswers: 30,
    totalQuestions: 200,
    duration: 118, // minutes
    completedAt: '2026-01-27',
    partResults: [
      { partNumber: 1, partTitle: 'Photographs', score: 90, correctAnswers: 9, totalQuestions: 10 },
      { partNumber: 2, partTitle: 'Question-Response', score: 85, correctAnswers: 26, totalQuestions: 30 },
      { partNumber: 3, partTitle: 'Conversations', score: 80, correctAnswers: 24, totalQuestions: 30 },
      { partNumber: 4, partTitle: 'Talks', score: 75, correctAnswers: 23, totalQuestions: 30 },
      { partNumber: 5, partTitle: 'Incomplete Sentences', score: 88, correctAnswers: 35, totalQuestions: 40 },
      { partNumber: 6, partTitle: 'Text Completion', score: 82, correctAnswers: 10, totalQuestions: 12 },
      { partNumber: 7, partTitle: 'Reading Comprehension', score: 78, correctAnswers: 38, totalQuestions: 48 },
    ],
  }

  const scorePercentage = (result.totalScore / result.maxScore) * 100
  const accuracyPercentage = (result.correctAnswers / result.totalQuestions) * 100

  const container = {
    hidden: { opacity: 0 },
    show: {
      opacity: 1,
      transition: {
        staggerChildren: 0.1,
      },
    },
  }

  const item = {
    hidden: { opacity: 0, y: 20 },
    show: { opacity: 1, y: 0 },
  }

  return (
    <div className="space-y-8">
      {/* Header */}
      <motion.div
        initial={{ opacity: 0, y: -20 }}
        animate={{ opacity: 1, y: 0 }}
        className="text-center space-y-4"
      >
        <motion.div
          initial={{ scale: 0 }}
          animate={{ scale: 1 }}
          transition={{ delay: 0.2, type: 'spring' }}
          className="inline-flex h-20 w-20 items-center justify-center rounded-full bg-gradient-to-br from-primary to-primary/60"
        >
          <Trophy className="h-10 w-10 text-white" />
        </motion.div>
        <h1 className="text-4xl font-bold">Test Completed!</h1>
        <p className="text-muted-foreground">{result.testName}</p>
      </motion.div>

      {/* Score Overview */}
      <motion.div
        initial={{ opacity: 0, scale: 0.9 }}
        animate={{ opacity: 1, scale: 1 }}
        transition={{ delay: 0.3 }}
      >
        <Card className="border-2">
          <CardContent className="pt-6">
            <div className="text-center space-y-4">
              <div>
                <p className="text-sm text-muted-foreground mb-2">Your Score</p>
                <p className="text-6xl font-bold text-primary">{result.totalScore}</p>
                <p className="text-muted-foreground">out of {result.maxScore}</p>
              </div>
              <Progress value={scorePercentage} className="h-3" />
              <div className="flex items-center justify-center gap-8 text-sm">
                <div className="flex items-center gap-2">
                  <CheckCircle2 className="h-4 w-4 text-emerald-500" />
                  <span>{result.correctAnswers} Correct</span>
                </div>
                <div className="flex items-center gap-2">
                  <XCircle className="h-4 w-4 text-destructive" />
                  <span>{result.incorrectAnswers} Incorrect</span>
                </div>
                <div className="flex items-center gap-2">
                  <Clock className="h-4 w-4 text-muted-foreground" />
                  <span>{result.duration} minutes</span>
                </div>
              </div>
            </div>
          </CardContent>
        </Card>
      </motion.div>

      {/* Stats Grid */}
      <motion.div
        variants={container}
        initial="hidden"
        animate="show"
        className="grid gap-4 md:grid-cols-3"
      >
        <motion.div variants={item}>
          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Accuracy</CardTitle>
              <Target className="h-4 w-4 text-muted-foreground" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">{accuracyPercentage.toFixed(1)}%</div>
              <Progress value={accuracyPercentage} className="mt-2" />
            </CardContent>
          </Card>
        </motion.div>

        <motion.div variants={item}>
          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Performance</CardTitle>
              <TrendingUp className="h-4 w-4 text-muted-foreground" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">
                {scorePercentage >= 80 ? 'Excellent' : scorePercentage >= 60 ? 'Good' : 'Fair'}
              </div>
              <p className="text-xs text-muted-foreground mt-1">
                {scorePercentage >= 80 ? 'Outstanding work!' : scorePercentage >= 60 ? 'Keep it up!' : 'Keep practicing!'}
              </p>
            </CardContent>
          </Card>
        </motion.div>

        <motion.div variants={item}>
          <Card>
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">Grade</CardTitle>
              <Trophy className="h-4 w-4 text-muted-foreground" />
            </CardHeader>
            <CardContent>
              <div className="text-2xl font-bold">
                {scorePercentage >= 90 ? 'A' : scorePercentage >= 80 ? 'B' : scorePercentage >= 70 ? 'C' : 'D'}
              </div>
              <Badge variant={scorePercentage >= 80 ? 'success' : 'default'} className="mt-2">
                {scorePercentage >= 80 ? 'Pass' : 'Review Needed'}
              </Badge>
            </CardContent>
          </Card>
        </motion.div>
      </motion.div>

      {/* Part Results */}
      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ delay: 0.6 }}
      >
        <Card>
          <CardHeader>
            <CardTitle>Results by Part</CardTitle>
            <CardDescription>Detailed breakdown of your performance</CardDescription>
          </CardHeader>
          <CardContent>
            <div className="space-y-4">
              {result.partResults.map((part, index) => (
                <motion.div
                  key={part.partNumber}
                  initial={{ opacity: 0, x: -20 }}
                  animate={{ opacity: 1, x: 0 }}
                  transition={{ delay: 0.7 + index * 0.1 }}
                  className="space-y-2"
                >
                  <div className="flex items-center justify-between">
                    <div>
                      <p className="font-medium">
                        Part {part.partNumber}: {part.partTitle}
                      </p>
                      <p className="text-sm text-muted-foreground">
                        {part.correctAnswers} / {part.totalQuestions} correct
                      </p>
                    </div>
                    <div className="text-right">
                      <p className="text-2xl font-bold">{part.score}%</p>
                    </div>
                  </div>
                  <Progress value={part.score} />
                </motion.div>
              ))}
            </div>
          </CardContent>
        </Card>
      </motion.div>

      {/* Weak Skills */}
      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ delay: 0.8 }}
      >
        <Card className="border-orange-500/50 bg-orange-500/5">
          <CardHeader>
            <CardTitle className="flex items-center gap-2">
              <Target className="h-5 w-5" />
              Areas for Improvement
            </CardTitle>
          </CardHeader>
          <CardContent>
            <div className="space-y-2">
              {result.partResults
                .filter((part) => part.score < 80)
                .sort((a, b) => a.score - b.score)
                .map((part) => (
                  <div key={part.partNumber} className="flex items-center justify-between p-3 rounded-lg bg-background">
                    <span>Part {part.partNumber}: {part.partTitle}</span>
                    <Badge variant="outline">{part.score}%</Badge>
                  </div>
                ))}
              {result.partResults.every((part) => part.score >= 80) && (
                <p className="text-center text-muted-foreground py-4">
                  Great job! All parts scored above 80%
                </p>
              )}
            </div>
          </CardContent>
        </Card>
      </motion.div>

      {/* Actions */}
      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ delay: 0.9 }}
        className="flex gap-4"
      >
        <Button size="lg" className="flex-1" onClick={() => window.location.href = '/tests'}>
          Take Another Test
        </Button>
        <Button size="lg" variant="outline" className="flex-1" onClick={() => window.location.href = '/dashboard'}>
          Back to Dashboard
        </Button>
      </motion.div>
    </div>
  )
}
