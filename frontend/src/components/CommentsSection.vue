<template>
  <div class="comments-section">
    <h2 class="section-title">Comments</h2>
    
    <div class="comment-notice">
      <p>Commenting is limited to medical professionals. To comment please <a href="#" class="link">Log in</a>.</p>
      <p class="notice-text">Comments are moderated and should be professional in tone and on topic. You must declare any conflicts of interest related to your comments and responses. Please see our Commenting Guide for further information. We reserve the right to remove posts at our sole discretion.</p>
    </div>

    <div class="comment-form">
      <h3>Add a Comment</h3>
      <form @submit.prevent="submitComment">
        <div class="form-group">
          <label for="authorName">Your Name</label>
          <input 
            type="text" 
            id="authorName" 
            v-model="newComment.authorName" 
            placeholder="Dr. John Smith"
            required
          />
        </div>
        <div class="form-group">
          <label for="authorTitle">Title/Affiliation</label>
          <input 
            type="text" 
            id="authorTitle" 
            v-model="newComment.authorTitle" 
            placeholder="Cardiologist, University Hospital"
            required
          />
        </div>
        <div class="form-group">
          <label for="commentContent">Comment</label>
          <textarea 
            id="commentContent" 
            v-model="newComment.content" 
            rows="4"
            placeholder="Share your professional insights..."
            required
          ></textarea>
        </div>
        <button type="submit" class="btn-primary">Post Comment</button>
      </form>
    </div>

    <div class="comments-list">
      <div v-for="comment in comments" :key="comment.id" class="comment-card">
        <div class="comment-header">
          <div class="comment-author">
            <h4 class="author-name">{{ comment.authorName }}</h4>
            <p class="author-title">{{ comment.authorTitle }}</p>
          </div>
          <span class="comment-time">{{ comment.timestamp }}</span>
        </div>
        <div class="comment-content">
          {{ comment.content }}
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'CommentsSection',
  props: {
    comments: {
      type: Array,
      required: true
    }
  },
  data() {
    return {
      newComment: {
        authorName: '',
        authorTitle: '',
        content: ''
      }
    }
  },
  methods: {
    submitComment() {
      this.$emit('add-comment', { ...this.newComment })
      this.newComment = {
        authorName: '',
        authorTitle: '',
        content: ''
      }
    }
  }
}
</script>
