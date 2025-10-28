<template>
  <div class="article-page">
    <div v-if="loading" class="loading">Loading...</div>
    <div v-else>
      <Breadcrumb :category="article.category" :title="article.title" />
      
      <article class="article-content">
        <div class="article-header">
          <div class="article-category">{{ article.category }}</div>
          <h1 class="article-title">{{ article.title }}</h1>
          
          <div class="article-meta">
            <div class="authors-list">
              <span v-for="(author, index) in article.authors" :key="index">
                {{ author.name }}<span v-if="index < article.authors.length - 1">; </span>
              </span>
            </div>
            <div class="article-info">
              <span class="publish-date">{{ article.publishDate }}</span>
              <span class="divider">•</span>
              <span class="views">{{ article.views }} views</span>
              <span class="divider">•</span>
              <span class="saved">{{ article.savedCount }} saved</span>
            </div>
          </div>
        </div>

        <AuthorDisclosures :authors="article.authors" />

        <div class="article-summary">
          <p>{{ article.summary }}</p>
        </div>

        <div class="article-body" v-html="article.content"></div>

        <div class="article-footer">
          <div class="citation">
            <strong>Cite this:</strong> {{ article.title }} - MedReference - {{ article.publishDate }}
          </div>
        </div>
      </article>

      <QASection :questions="questions" />
      
      <CommentsSection :comments="comments" @add-comment="handleAddComment" />
    </div>
  </div>
</template>

<script>
import axios from 'axios'
import Breadcrumb from './Breadcrumb.vue'
import AuthorDisclosures from './AuthorDisclosures.vue'
import QASection from './QASection.vue'
import CommentsSection from './CommentsSection.vue'

export default {
  name: 'ArticlePage',
  components: {
    Breadcrumb,
    AuthorDisclosures,
    QASection,
    CommentsSection
  },
  data() {
    return {
      loading: true,
      article: {},
      questions: [],
      comments: []
    }
  },
  mounted() {
    this.fetchData()
  },
  methods: {
    async fetchData() {
      try {
        const [articleRes, questionsRes, commentsRes] = await Promise.all([
          axios.get('/api/article'),
          axios.get('/api/questions'),
          axios.get('/api/comments')
        ])
        
        this.article = articleRes.data
        this.questions = questionsRes.data
        this.comments = commentsRes.data
        this.loading = false
      } catch (error) {
        console.error('Error fetching data:', error)
        this.loading = false
      }
    },
    async handleAddComment(comment) {
      try {
        const response = await axios.post('/api/comments', comment)
        this.comments.unshift(response.data)
      } catch (error) {
        console.error('Error adding comment:', error)
      }
    }
  }
}
</script>
