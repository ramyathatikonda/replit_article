<template>
  <div class="article-page">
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
    
    <CommentsSection :comments="comments" @add-comment="handleAddComment" />
  </div>
</template>

<script>
import Breadcrumb from './Breadcrumb.vue'
import AuthorDisclosures from './AuthorDisclosures.vue'
import CommentsSection from './CommentsSection.vue'
import { articleData, commentsData } from '../data/articleData.js'

export default {
  name: 'ArticlePage',
  components: {
    Breadcrumb,
    AuthorDisclosures,
    CommentsSection
  },
  data() {
    return {
      article: articleData,
      comments: [...commentsData]
    }
  },
  methods: {
    handleAddComment(comment) {
      const newComment = {
        id: 'c' + Date.now(),
        authorName: comment.authorName,
        authorTitle: comment.authorTitle,
        content: comment.content,
        timestamp: 'Just now'
      }
      this.comments.unshift(newComment)
    }
  }
}
</script>
