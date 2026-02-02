import { useState, useRef } from 'react'
import { motion } from 'framer-motion'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Mic, Square, Play, Pause, Send } from 'lucide-react'

export function SpeakingPage() {
  const [isRecording, setIsRecording] = useState(false)
  const [isPaused, setIsPaused] = useState(false)
  const [recordingTime, setRecordingTime] = useState(0)
  const [hasRecording, setHasRecording] = useState(false)
  const timerRef = useRef<ReturnType<typeof setInterval> | undefined>(undefined)

  const startRecording = () => {
    setIsRecording(true)
    setRecordingTime(0)
    timerRef.current = setInterval(() => {
      setRecordingTime((prev) => prev + 1)
    }, 1000)
  }

  const stopRecording = () => {
    setIsRecording(false)
    setIsPaused(false)
    setHasRecording(true)
    if (timerRef.current) {
      clearInterval(timerRef.current)
    }
  }

  const togglePause = () => {
    setIsPaused(!isPaused)
    if (!isPaused) {
      if (timerRef.current) {
        clearInterval(timerRef.current)
      }
    } else {
      timerRef.current = setInterval(() => {
        setRecordingTime((prev) => prev + 1)
      }, 1000)
    }
  }

  const formatTime = (seconds: number) => {
    const mins = Math.floor(seconds / 60)
    const secs = seconds % 60
    return `${mins.toString().padStart(2, '0')}:${secs.toString().padStart(2, '0')}`
  }

  return (
    <div className="max-w-4xl mx-auto space-y-8">
      <motion.div
        initial={{ opacity: 0, y: -20 }}
        animate={{ opacity: 1, y: 0 }}
        className="space-y-2"
      >
        <h1 className="text-4xl font-bold tracking-tight">Speaking Practice</h1>
        <p className="text-muted-foreground">Record your response and get AI feedback</p>
      </motion.div>

      {/* Question Card */}
      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ delay: 0.1 }}
      >
        <Card className="border-2">
          <CardHeader>
            <CardTitle>Question 1</CardTitle>
            <CardDescription>Describe your favorite place to visit</CardDescription>
          </CardHeader>
          <CardContent>
            <p className="text-lg">
              Describe a place you like to visit. You should say:
            </p>
            <ul className="list-disc list-inside mt-4 space-y-2 text-muted-foreground">
              <li>Where it is</li>
              <li>How often you go there</li>
              <li>What you do there</li>
              <li>And explain why you like this place</li>
            </ul>
            <div className="mt-4 p-4 rounded-lg bg-primary/10 border border-primary/20">
              <p className="text-sm font-medium">Preparation time: 1 minute</p>
              <p className="text-sm font-medium">Speaking time: 2 minutes</p>
            </div>
          </CardContent>
        </Card>
      </motion.div>

      {/* Recording Interface */}
      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ delay: 0.2 }}
      >
        <Card className="border-2">
          <CardContent className="pt-6">
            <div className="flex flex-col items-center space-y-6">
              {/* Waveform Visualization */}
              <div className="w-full h-32 flex items-center justify-center gap-1">
                {Array.from({ length: 50 }).map((_, i) => (
                  <motion.div
                    key={i}
                    className="w-1 bg-primary rounded-full"
                    animate={{
                      height: isRecording && !isPaused ? [20, Math.random() * 100 + 20, 20] : 20,
                    }}
                    transition={{
                      duration: 0.5,
                      repeat: Infinity,
                      delay: i * 0.02,
                    }}
                  />
                ))}
              </div>

              {/* Timer */}
              <div className="text-4xl font-bold font-mono">
                {formatTime(recordingTime)}
              </div>

              {/* Controls */}
              <div className="flex items-center gap-4">
                {!isRecording && !hasRecording && (
                  <Button
                    size="lg"
                    onClick={startRecording}
                    className="h-16 w-16 rounded-full"
                  >
                    <Mic className="h-6 w-6" />
                  </Button>
                )}

                {isRecording && (
                  <>
                    <Button
                      size="lg"
                      variant="outline"
                      onClick={togglePause}
                      className="h-16 w-16 rounded-full"
                    >
                      {isPaused ? <Play className="h-6 w-6" /> : <Pause className="h-6 w-6" />}
                    </Button>
                    <Button
                      size="lg"
                      variant="destructive"
                      onClick={stopRecording}
                      className="h-16 w-16 rounded-full"
                    >
                      <Square className="h-6 w-6" />
                    </Button>
                  </>
                )}

                {hasRecording && !isRecording && (
                  <>
                    <Button
                      size="lg"
                      onClick={startRecording}
                      variant="outline"
                      className="h-16 w-16 rounded-full"
                    >
                      <Mic className="h-6 w-6" />
                    </Button>
                    <Button
                      size="lg"
                      className="h-16 px-8 rounded-full"
                    >
                      <Send className="h-6 w-6 mr-2" />
                      Submit for Feedback
                    </Button>
                  </>
                )}
              </div>

              <p className="text-sm text-muted-foreground">
                {!isRecording && !hasRecording && 'Click the microphone to start recording'}
                {isRecording && !isPaused && 'Recording... Click pause or stop when finished'}
                {isRecording && isPaused && 'Recording paused'}
                {hasRecording && !isRecording && 'Recording complete! Submit for AI feedback or record again'}
              </p>
            </div>
          </CardContent>
        </Card>
      </motion.div>

      {/* AI Feedback Placeholder */}
      {hasRecording && (
        <motion.div
          initial={{ opacity: 0, y: 20 }}
          animate={{ opacity: 1, y: 0 }}
        >
          <Card className="border-2 border-primary/50">
            <CardHeader>
              <CardTitle>AI Feedback</CardTitle>
              <CardDescription>Analysis of your speaking performance</CardDescription>
            </CardHeader>
            <CardContent>
              <div className="space-y-4">
                <div className="p-4 rounded-lg bg-muted">
                  <p className="font-medium mb-2">Pronunciation</p>
                  <div className="flex items-center gap-2">
                    <div className="flex-1 h-2 bg-background rounded-full overflow-hidden">
                      <div className="h-full w-[85%] bg-emerald-500" />
                    </div>
                    <span className="text-sm font-semibold">85%</span>
                  </div>
                </div>

                <div className="p-4 rounded-lg bg-muted">
                  <p className="font-medium mb-2">Fluency</p>
                  <div className="flex items-center gap-2">
                    <div className="flex-1 h-2 bg-background rounded-full overflow-hidden">
                      <div className="h-full w-[78%] bg-blue-500" />
                    </div>
                    <span className="text-sm font-semibold">78%</span>
                  </div>
                </div>

                <div className="p-4 rounded-lg bg-muted">
                  <p className="font-medium mb-2">Vocabulary</p>
                  <div className="flex items-center gap-2">
                    <div className="flex-1 h-2 bg-background rounded-full overflow-hidden">
                      <div className="h-full w-[82%] bg-purple-500" />
                    </div>
                    <span className="text-sm font-semibold">82%</span>
                  </div>
                </div>

                <div className="p-4 rounded-lg bg-primary/10 border border-primary/20">
                  <p className="font-medium mb-2">Suggestions</p>
                  <ul className="list-disc list-inside space-y-1 text-sm text-muted-foreground">
                    <li>Try to speak more fluently without long pauses</li>
                    <li>Use more varied vocabulary to describe places</li>
                    <li>Great pronunciation overall!</li>
                  </ul>
                </div>
              </div>
            </CardContent>
          </Card>
        </motion.div>
      )}
    </div>
  )
}
