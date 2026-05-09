<template>
  <div class="container">
    <h1>自动化内容生成 Agent</h1>
    <input v-model="topic" placeholder="输入主题" />
    <button @click="generate">生成文案</button>

    <div v-if="contents.length">
      <h2>生成结果 (共 {{contents.length}} 条)</h2>
      <ul>
        <li v-for="(c, i) in contents" :key="i">{{ c }}</li>
      </ul>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import axios from 'axios'
const topic = ref('')
const contents = ref([])
async function generate() {
  if (!topic.value) return alert("请输入主题")
  try {
    const res = await axios.post('http://localhost:8080/api/agent/generate', { topic: topic.value })
    contents.value = res.data.contents
  } catch (err) {
    console.error(err)
    alert("生成失败")
  }
}
</script>

<style>
.container { max-width: 600px; margin: 50px auto; }
input { width: 70%; padding: 5px; margin-right: 10px; }
button { padding: 5px 10px; }
</style>