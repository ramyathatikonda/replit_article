<template>
  <div id="app">
    <Header />
    <main class="main-content">
      <div class="container">
        <ArticlePage />
      </div>
    </main>
    <Footer />
  </div>
</template>

<script>
import Header from './components/Header.vue'
import ArticlePage from './components/ArticlePage.vue'
import Footer from './components/Footer.vue'

export default {
  name: 'App',
  components: {
    Header,
    ArticlePage,
    Footer
  }
}
</script>
