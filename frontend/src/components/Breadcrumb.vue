<template>
  <nav class="breadcrumb">
    <a href="#" class="breadcrumb-link">Home</a>
    <span class="breadcrumb-separator">›</span>
    <a href="#" class="breadcrumb-link">{{ category }}</a>
    <span class="breadcrumb-separator">›</span>
    <span class="breadcrumb-current">Article</span>
  </nav>
</template>

<script>
export default {
  name: 'Breadcrumb',
  props: {
    category: String,
    title: String
  }
}
</script>
