<template>
  <div class="qa-section">
    <h2 class="section-title">Test Your Knowledge</h2>
    <p class="qa-intro">How familiar are you with cardiovascular disease management? Test your knowledge with this quiz.</p>
    
    <div class="questions-list">
      <div v-for="(question, index) in questions" :key="question.id" class="question-card">
        <div class="question-header">
          <span class="question-number">Question {{ index + 1 }}/{{ questions.length }}</span>
          <h3 class="question-text">{{ question.questionText }}</h3>
        </div>
        
        <div class="question-options">
          <div 
            v-for="(option, optIndex) in question.options" 
            :key="optIndex"
            class="option-item"
            :class="{ 
              'selected': selectedAnswers[question.id] === option,
              'correct': showAnswers[question.id] && option === question.correctAnswer,
              'incorrect': showAnswers[question.id] && selectedAnswers[question.id] === option && option !== question.correctAnswer
            }"
            @click="selectAnswer(question.id, option)"
          >
            <span class="option-radio"></span>
            <span class="option-text">{{ option }}</span>
          </div>
        </div>

        <div v-if="!showAnswers[question.id]" class="question-actions">
          <button 
            class="btn-primary" 
            :disabled="!selectedAnswers[question.id]"
            @click="submitAnswer(question.id)"
          >
            Submit Answer
          </button>
        </div>

        <div v-if="showAnswers[question.id]" class="answer-explanation">
          <div class="explanation-header">
            <span v-if="selectedAnswers[question.id] === question.correctAnswer" class="result-correct">
              ✓ Correct!
            </span>
            <span v-else class="result-incorrect">
              ✗ Incorrect
            </span>
          </div>
          <div class="explanation-text">
            <strong>Explanation:</strong> {{ question.explanation }}
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'QASection',
  props: {
    questions: {
      type: Array,
      required: true
    }
  },
  data() {
    return {
      selectedAnswers: {},
      showAnswers: {}
    }
  },
  methods: {
    selectAnswer(questionId, option) {
      if (!this.showAnswers[questionId]) {
        this.selectedAnswers[questionId] = option
      }
    },
    submitAnswer(questionId) {
      this.showAnswers[questionId] = true
    }
  }
}
</script>
