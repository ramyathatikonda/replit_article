<template>
  <div class="author-disclosures">
    <h2 class="section-title">Authors and Disclosures</h2>
    <div class="authors">
      <div v-for="(author, index) in authors" :key="index" class="author-card">
        <h3 class="author-name">{{ author.name }}</h3>
        <p class="author-title">{{ author.title }}</p>
        <p class="author-affiliation">{{ author.affiliation }}</p>
        <div class="author-disclosure">
          <strong>Disclosure:</strong> {{ author.disclosure }}
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AuthorDisclosures',
  props: {
    authors: {
      type: Array,
      required: true
    }
  }
}
</script>
