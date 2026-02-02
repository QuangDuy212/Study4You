import { useState } from 'react'
import { motion } from 'framer-motion'
import { useNavigate } from 'react-router-dom'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Badge } from '@/components/ui/badge'
import { Search, Clock, FileText, Play } from 'lucide-react'

export function TestListPage() {
  const navigate = useNavigate()
  const [searchQuery, setSearchQuery] = useState('')
  const [selectedDifficulty, setSelectedDifficulty] = useState<string>('all')

  // Mock data - will be replaced with API call
  const tests = [
    {
      id: '1',
      title: 'TOEIC Full Practice Test 1',
      description: 'Complete TOEIC test with all 7 parts - Listening and Reading',
      duration: 120,
      difficulty: 'hard' as const,
      totalQuestions: 200,
      parts: 7,
    },
    {
      id: '2',
      title: 'IELTS Reading Mock Test',
      description: 'Academic reading test with 3 passages',
      duration: 60,
      difficulty: 'medium' as const,
      totalQuestions: 40,
      parts: 3,
    },
    {
      id: '3',
      title: 'TOEIC Listening Practice',
      description: 'Focus on listening skills - Parts 1-4',
      duration: 45,
      difficulty: 'medium' as const,
      totalQuestions: 100,
      parts: 4,
    },
    {
      id: '4',
      title: 'TOEIC Reading Practice',
      description: 'Focus on reading comprehension - Parts 5-7',
      duration: 75,
      difficulty: 'hard' as const,
      totalQuestions: 100,
      parts: 3,
    },
    {
      id: '5',
      title: 'Basic Grammar Test',
      description: 'Essential grammar rules and practice',
      duration: 30,
      difficulty: 'easy' as const,
      totalQuestions: 50,
      parts: 1,
    },
  ]

  const filteredTests = tests.filter((test) => {
    const matchesSearch = test.title.toLowerCase().includes(searchQuery.toLowerCase()) ||
      test.description.toLowerCase().includes(searchQuery.toLowerCase())
    const matchesDifficulty = selectedDifficulty === 'all' || test.difficulty === selectedDifficulty
    return matchesSearch && matchesDifficulty
  })

  const getDifficultyColor = (difficulty: string) => {
    switch (difficulty) {
      case 'easy':
        return 'success'
      case 'medium':
        return 'default'
      case 'hard':
        return 'destructive'
      default:
        return 'secondary'
    }
  }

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
    <div className="space-y-6">
      <motion.div
        initial={{ opacity: 0, y: -20 }}
        animate={{ opacity: 1, y: 0 }}
        className="space-y-2"
      >
        <h1 className="text-4xl font-bold tracking-tight">Available Tests</h1>
        <p className="text-muted-foreground">Choose a test to start practicing</p>
      </motion.div>

      {/* Filters */}
      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ delay: 0.1 }}
        className="flex flex-col sm:flex-row gap-4"
      >
        <div className="relative flex-1">
          <Search className="absolute left-3 top-3 h-4 w-4 text-muted-foreground" />
          <Input
            placeholder="Search tests..."
            className="pl-10"
            value={searchQuery}
            onChange={(e) => setSearchQuery(e.target.value)}
          />
        </div>
        <div className="flex gap-2">
          {['all', 'easy', 'medium', 'hard'].map((difficulty) => (
            <Button
              key={difficulty}
              variant={selectedDifficulty === difficulty ? 'default' : 'outline'}
              onClick={() => setSelectedDifficulty(difficulty)}
              className="capitalize"
            >
              {difficulty}
            </Button>
          ))}
        </div>
      </motion.div>

      {/* Test Grid */}
      <motion.div
        variants={container}
        initial="hidden"
        animate="show"
        className="grid gap-6 md:grid-cols-2 lg:grid-cols-3"
      >
        {filteredTests.map((test) => (
          <motion.div key={test.id} variants={item}>
            <Card className="h-full flex flex-col border-2 hover:border-primary hover:shadow-lg transition-all duration-300 group">
              <CardHeader>
                <div className="flex items-start justify-between gap-2">
                  <CardTitle className="text-lg group-hover:text-primary transition-colors">
                    {test.title}
                  </CardTitle>
                  <Badge variant={getDifficultyColor(test.difficulty)}>
                    {test.difficulty}
                  </Badge>
                </div>
                <CardDescription className="line-clamp-2">
                  {test.description}
                </CardDescription>
              </CardHeader>
              <CardContent className="flex-1 flex flex-col justify-between">
                <div className="space-y-2 mb-4">
                  <div className="flex items-center gap-2 text-sm text-muted-foreground">
                    <Clock className="h-4 w-4" />
                    <span>{test.duration} minutes</span>
                  </div>
                  <div className="flex items-center gap-2 text-sm text-muted-foreground">
                    <FileText className="h-4 w-4" />
                    <span>{test.totalQuestions} questions • {test.parts} parts</span>
                  </div>
                </div>
                <Button
                  className="w-full group-hover:scale-105 transition-transform"
                  onClick={() => navigate(`/test/${test.id}`)}
                >
                  <Play className="mr-2 h-4 w-4" />
                  Start Test
                </Button>
              </CardContent>
            </Card>
          </motion.div>
        ))}
      </motion.div>

      {filteredTests.length === 0 && (
        <motion.div
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          className="text-center py-12"
        >
          <p className="text-muted-foreground">No tests found matching your criteria</p>
        </motion.div>
      )}
    </div>
  )
}
