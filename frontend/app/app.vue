<script setup lang="ts">
useHead({
  meta: [
    { name: 'viewport', content: 'width=device-width, initial-scale=1' }
  ],
  link: [
    { rel: 'icon', href: '/favicon.ico' }
  ],
  htmlAttrs: {
    lang: 'pt-BR'
  }
})

const title = 'Projeto — Construa o futuro com performance'
const description = 'Uma plataforma moderna e completa para criar aplicações web escaláveis. Design elegante, desempenho excepcional e uma experiência de desenvolvimento que você vai amar.'

useSeoMeta({
  title,
  description,
  ogTitle: title,
  ogDescription: description,
  ogImage: 'https://ui.nuxt.com/assets/templates/nuxt/starter-light.png',
  twitterCard: 'summary_large_image'
})
</script>

<template>
  <UApp>
    <!-- Header minimalista sem TemplateMenu -->
    <UHeader>
      <template #left>
        <NuxtLink to="/">
          <AppLogo class="w-auto h-6 shrink-0" />
        </NuxtLink>
      </template>

      <template #center>
        <nav class="hidden sm:flex items-center gap-8 text-sm font-medium">
          <NuxtLink to="/#features" class="text-muted hover:text-foreground transition-colors">
            Recursos
          </NuxtLink>
          <NuxtLink to="/#testimonials" class="text-muted hover:text-foreground transition-colors">
            Depoimentos
          </NuxtLink>
          <NuxtLink to="/#cta" class="text-muted hover:text-foreground transition-colors">
            Contato
          </NuxtLink>
        </nav>
      </template>

      <template #right>
        <UColorModeButton />

        <UButton
          to="https://github.com"
          target="_blank"
          icon="i-simple-icons-github"
          aria-label="GitHub"
          color="neutral"
          variant="ghost"
        />
      </template>
    </UHeader>

    <UMain>
      <NuxtPage />
    </UMain>
  </UApp>
</template>