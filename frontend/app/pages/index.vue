<script setup lang="ts">
import { onMounted } from 'vue'

// ── Scroll Reveal ──
onMounted(() => {
  const observer = new IntersectionObserver(
    (entries) => {
      entries.forEach((entry) => {
        if (entry.isIntersecting) {
          entry.target.classList.add('revealed')
        }
      })
    },
    { threshold: 0.15, rootMargin: '0px 0px -60px 0px' }
  )

  document.querySelectorAll('.reveal').forEach((el) => observer.observe(el))

  // Contadores animados
  document.querySelectorAll('[data-count-to]').forEach((el) => {
    const target = parseInt(el.getAttribute('data-count-to') || '0', 10)
    const duration = 2000
    const startTime = performance.now()

    function updateCounter(currentTime: number) {
      const elapsed = currentTime - startTime
      const progress = Math.min(elapsed / duration, 1)
      const eased = 1 - Math.pow(1 - progress, 3)
      const current = Math.round(eased * target)
      el.textContent = current.toLocaleString('pt-BR')
      if (progress < 1) {
        requestAnimationFrame(updateCounter)
      }
    }

    const revealObserver = new IntersectionObserver(
      (entries) => {
        entries.forEach((entry) => {
          if (entry.isIntersecting) {
            requestAnimationFrame(updateCounter)
            revealObserver.unobserve(el)
          }
        })
      },
      { threshold: 0.5 }
    )
    revealObserver.observe(el)
  })
})
</script>

<template>
  <div class="overflow-hidden">
    <!-- ════════════════════════════════════════════════════════════════
         HERO
         ════════════════════════════════════════════════════════════════ -->
    <section class="hero-bg relative flex min-h-[90vh] items-center justify-center overflow-hidden px-4 pt-16 pb-24">
      <!-- Bolhas / Blobs decorativos animados -->
      <div class="blob w-72 h-72 top-[-5%] left-[-5%] bg-violet-500/30 animate-float" />
      <div class="blob w-96 h-96 top-[10%] right-[-10%] bg-cyan-500/20 animate-float-delayed" />
      <div class="blob w-80 h-80 bottom-[5%] left-[20%] bg-emerald-500/20 animate-float-slow" />
      <div class="blob w-64 h-64 bottom-[20%] right-[15%] bg-pink-500/20 animate-float" />

      <!-- Shapes decorativas flutuantes -->
      <div class="absolute w-16 h-16 border-2 border-violet-400/20 rounded-2xl top-[20%] left-[12%] rotate-12 animate-float hidden lg:block" />
      <div class="absolute w-12 h-12 border-2 border-cyan-400/20 rounded-full top-[60%] left-[8%] animate-float-delayed hidden lg:block" />
      <div class="absolute w-14 h-14 border-2 border-emerald-400/20 rounded-xl bottom-[30%] right-[10%] -rotate-12 animate-float-slow hidden lg:block" />
      <div class="absolute w-10 h-10 border-2 border-pink-400/20 rounded-full top-[30%] right-[12%] animate-float hidden lg:block" />

      <div class="relative z-10 mx-auto max-w-5xl text-center">
        <!-- Badge -->
        <div class="mb-8 reveal">
          <span class="glass inline-flex items-center gap-2 rounded-full px-5 py-2 text-sm font-medium text-white/80">
            <span class="h-2 w-2 rounded-full bg-violet-400 animate-pulse-glow" />
            Versão 2.0 — Agora ainda mais poderoso
          </span>
        </div>

        <!-- Título -->
        <h1 class="reveal reveal-delay-1 text-5xl leading-tight font-bold tracking-tight sm:text-6xl md:text-7xl lg:text-8xl">
          <span class="text-gradient-hero">Construa o futuro</span><br />
          <span class="text-white">com performance</span>
        </h1>

        <!-- Descrição -->
        <p class="reveal reveal-delay-2 mx-auto mt-6 max-w-2xl text-lg leading-relaxed text-white/60 sm:text-xl">
          Uma plataforma moderna e completa para criar aplicações web escaláveis.
          Design elegante, desempenho excepcional e uma experiência de desenvolvimento
          que você vai amar.
        </p>

        <!-- CTAs -->
        <div class="reveal reveal-delay-3 mt-10 flex flex-wrap items-center justify-center gap-4">
          <UButton
            label="Começar agora"
            to="#cta"
            size="xl"
            color="primary"
            variant="solid"
            class="animate-pulse-glow rounded-full px-8 shadow-lg shadow-violet-500/25"
            trailing-icon="i-lucide-arrow-right"
          />
          <UButton
            label="Saiba mais"
            to="#features"
            size="xl"
            color="neutral"
            variant="outline"
            class="rounded-full px-8 border-white/20 text-white hover:bg-white/10"
            icon="i-lucide-info"
          />
        </div>

        <!-- Métricas rápidas -->
        <div class="reveal reveal-delay-4 mt-20 flex flex-wrap items-center justify-center gap-8 sm:gap-12">
          <div class="text-center">
            <p class="text-3xl font-bold text-white">10k+</p>
            <p class="text-sm text-white/50">Usuários ativos</p>
          </div>
          <div class="h-10 w-px bg-white/10" />
          <div class="text-center">
            <p class="text-3xl font-bold text-white">99.9%</p>
            <p class="text-sm text-white/50">Uptime</p>
          </div>
          <div class="h-10 w-px bg-white/10" />
          <div class="text-center">
            <p class="text-3xl font-bold text-white">4.9</p>
            <p class="text-sm text-white/50">Avaliação ★</p>
          </div>
        </div>
      </div>
    </section>

    <!-- ════════════════════════════════════════════════════════════════
         FEATURES / RECURSOS
         ════════════════════════════════════════════════════════════════ -->
    <section id="features" class="relative px-4 py-24 sm:py-32">
      <!-- Background sutile -->
      <div class="blob w-[60vw] h-[60vw] top-[-20%] right-[-20%] bg-violet-500/5" />
      <div class="blob w-[50vw] h-[50vw] bottom-[-20%] left-[-15%] bg-cyan-500/5" />

      <div class="relative z-10 mx-auto max-w-7xl">
        <div class="mx-auto max-w-2xl text-center">
          <p class="reveal text-xs font-semibold uppercase tracking-widest text-violet-400">
            Recursos
          </p>
          <h2 class="reveal reveal-delay-1 mt-4 text-4xl font-bold tracking-tight sm:text-5xl">
            Tudo que você precisa,
            <span class="text-gradient">em um só lugar</span>
          </h2>
          <p class="reveal reveal-delay-2 mt-4 text-lg text-muted">
            Ferramentas poderosas e uma experiência refinada para você criar
            projetos incríveis com velocidade e qualidade.
          </p>
        </div>

        <div class="mt-20 grid gap-6 sm:grid-cols-2 lg:grid-cols-3">
          <!-- Card 1 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-1">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-violet-500/15 text-violet-400">
              <span class="i-lucide-rocket text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">Performance nativa</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Renderização SSR e SSG com otimizações automáticas. Carregamento
              instantâneo e scores perfeitos em Lighthouse.
            </p>
          </div>

          <!-- Card 2 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-2">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-cyan-500/15 text-cyan-400">
              <span class="i-lucide-palette text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">Design refinado</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Componentes elegantes com modo escuro nativo, tipografia impecável
              e animações sutis que encantam.
            </p>
          </div>

          <!-- Card 3 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-3">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-emerald-500/15 text-emerald-400">
              <span class="i-lucide-zap text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">DX excepcional</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Hot Module Replacement, TypeScript, auto-imports e ferramentas
              modernas para máxima produtividade.
            </p>
          </div>

          <!-- Card 4 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-1">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-fuchsia-500/15 text-fuchsia-400">
              <span class="i-lucide-shield-check text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">Seguro por padrão</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Práticas de segurança integradas, proteção contra XSS e headers
              HTTP seguros configurados automaticamente.
            </p>
          </div>

          <!-- Card 5 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-2">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-amber-500/15 text-amber-400">
              <span class="i-lucide-blocks text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">Componentes riquíssimos</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Mais de 100 componentes acessíveis e responsivos prontos para uso.
              Menos código, mais funcionalidade.
            </p>
          </div>

          <!-- Card 6 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-3">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-rose-500/15 text-rose-400">
              <span class="i-lucide-code-2 text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">TypeScript nativo</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Type safety de ponta a ponta com inferência inteligente e
              autocomplete rico no seu editor favorito.
            </p>
          </div>
        </div>
      </div>
    </section>

    <!-- ════════════════════════════════════════════════════════════════
         STATS / ESTATÍSTICAS
         ════════════════════════════════════════════════════════════════ -->
    <section class="relative px-4 py-24 sm:py-28">
      <div class="absolute inset-0 bg-gradient-to-b from-transparent via-violet-500/5 to-transparent" />
      <div class="relative z-10 mx-auto max-w-7xl">
        <div class="grid gap-6 sm:grid-cols-2 lg:grid-cols-4">
          <div class="glass-strong rounded-2xl p-8 text-center card-hover reveal reveal-delay-1">
            <p class="text-5xl font-bold text-gradient">
              <span data-count-to="10000">0</span><span class="text-white">+</span>
            </p>
            <p class="mt-2 text-sm font-medium text-white/60 uppercase tracking-wider">Usuários ativos</p>
          </div>

          <div class="glass-strong rounded-2xl p-8 text-center card-hover reveal reveal-delay-2">
            <p class="text-5xl font-bold text-gradient">
              <span data-count-to="100">0</span><span class="text-white">%</span>
            </p>
            <p class="mt-2 text-sm font-medium text-white/60 uppercase tracking-wider">Satisfação</p>
          </div>

          <div class="glass-strong rounded-2xl p-8 text-center card-hover reveal reveal-delay-3">
            <p class="text-5xl font-bold text-gradient">
              <span data-count-to="50">0</span><span class="text-white">+</span>
            </p>
            <p class="mt-2 text-sm font-medium text-white/60 uppercase tracking-wider">Integrações</p>
          </div>

          <div class="glass-strong rounded-2xl p-8 text-center card-hover reveal reveal-delay-4">
            <p class="text-5xl font-bold text-gradient">
              <span data-count-to="5000">0</span><span class="text-white">+</span>
            </p>
            <p class="mt-2 text-sm font-medium text-white/60 uppercase tracking-wider">Stars no GitHub</p>
          </div>
        </div>
      </div>
    </section>

    <!-- ════════════════════════════════════════════════════════════════
         TESTIMONIALS / DEPOIMENTOS
         ════════════════════════════════════════════════════════════════ -->
    <section id="testimonials" class="relative px-4 py-24 sm:py-32">
      <div class="blob w-[50vw] h-[50vw] top-[10%] left-[-25%] bg-violet-500/5" />

      <div class="relative z-10 mx-auto max-w-7xl">
        <div class="mx-auto max-w-2xl text-center">
          <p class="reveal text-xs font-semibold uppercase tracking-widest text-violet-400">
            Depoimentos
          </p>
          <h2 class="reveal reveal-delay-1 mt-4 text-4xl font-bold tracking-tight sm:text-5xl">
            O que nossos <span class="text-gradient">usuários dizem</span>
          </h2>
        </div>

        <div class="mt-16 grid gap-6 sm:grid-cols-2 lg:grid-cols-3">
          <!-- Depoimento 1 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-1">
            <div class="flex items-center gap-1 text-amber-400">
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
            </div>
            <p class="mt-6 leading-relaxed text-white/70 italic">
              "A melhor plataforma que já usei. O design é impecável e a
              performance é surreal. Reduzimos nosso tempo de entrega em 60%."
            </p>
            <div class="mt-6 flex items-center gap-4">
              <div class="flex h-12 w-12 items-center justify-center rounded-full bg-violet-500/20 text-violet-300 font-bold text-lg">
                L
              </div>
              <div>
                <p class="text-sm font-semibold text-white">Lucas Almeida</p>
                <p class="text-xs text-white/50">CTO — TechFlow</p>
              </div>
            </div>
          </div>

          <!-- Depoimento 2 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-2">
            <div class="flex items-center gap-1 text-amber-400">
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
            </div>
            <p class="mt-6 leading-relaxed text-white/70 italic">
              "Desde que adotamos esta stack, nossa produtividade disparou.
              A experiência de desenvolvimento é simplesmente viciante."
            </p>
            <div class="mt-6 flex items-center gap-4">
              <div class="flex h-12 w-12 items-center justify-center rounded-full bg-cyan-500/20 text-cyan-300 font-bold text-lg">
                J
              </div>
              <div>
                <p class="text-sm font-semibold text-white">Juliana Costa</p>
                <p class="text-xs text-white/50">Lead Developer — DataBridge</p>
              </div>
            </div>
          </div>

          <!-- Depoimento 3 -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-3">
            <div class="flex items-center gap-1 text-amber-400">
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
              <span class="i-lucide-star text-lg" />
            </div>
            <p class="mt-6 leading-relaxed text-white/70 italic">
              "O suporte da comunidade é incrível. Qualquer dúvida é respondida
              em minutos. E a documentação é das melhores que já vi."
            </p>
            <div class="mt-6 flex items-center gap-4">
              <div class="flex h-12 w-12 items-center justify-center rounded-full bg-emerald-500/20 text-emerald-300 font-bold text-lg">
                R
              </div>
              <div>
                <p class="text-sm font-semibold text-white">Rafael Oliveira</p>
                <p class="text-xs text-white/50">Freelancer — Full Stack</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- ════════════════════════════════════════════════════════════════
         CTA FINAL
         ════════════════════════════════════════════════════════════════ -->
    <section id="cta" class="relative px-4 py-28 sm:py-40">
      <!-- Background gradiente animado -->
      <div
        class="absolute inset-0 animate-gradient"
        style="background: linear-gradient(135deg, #1a1040, #0f172a, #0f0c29, #1a0a30); background-size: 400% 400%;"
      />
      <div class="absolute inset-0 bg-gradient-to-t from-black/30 to-transparent" />

      <!-- Blobs -->
      <div class="blob w-80 h-80 top-[-10%] left-[10%] bg-violet-500/20 animate-float" />
      <div class="blob w-96 h-96 bottom-[-15%] right-[5%] bg-cyan-500/15 animate-float-delayed" />

      <div class="relative z-10 mx-auto max-w-4xl text-center">
        <h2 class="reveal text-4xl font-bold tracking-tight sm:text-5xl lg:text-6xl">
          <span class="text-white">Pronto para</span><br />
          <span class="text-gradient-hero">transformar suas ideias?</span>
        </h2>

        <p class="reveal reveal-delay-1 mx-auto mt-6 max-w-2xl text-lg text-white/60 sm:text-xl">
          Junte-se a milhares de desenvolvedores que já estão construindo
          o futuro com a plataforma mais moderna e performática do mercado.
        </p>

        <div class="reveal reveal-delay-2 mt-10 flex flex-wrap items-center justify-center gap-4">
          <UButton
            label="Iniciar gratuitamente"
            size="xl"
            color="primary"
            variant="solid"
            class="rounded-full px-10 py-3 shadow-lg shadow-violet-500/30 animate-pulse-glow text-base"
            trailing-icon="i-lucide-arrow-right"
            to="#"
          />
          <UButton
            label="Ver documentação"
            size="xl"
            color="neutral"
            variant="outline"
            class="rounded-full px-8 border-white/20 text-white hover:bg-white/10 text-base"
            icon="i-lucide-book-open"
            to="#"
          />
        </div>
      </div>
    </section>

    <!-- ════════════════════════════════════════════════════════════════
         FOOTER
         ════════════════════════════════════════════════════════════════ -->
    <footer class="relative border-t border-white/5 px-4 py-12">
      <div class="mx-auto flex max-w-7xl flex-col items-center justify-between gap-6 sm:flex-row">
        <p class="text-sm text-white/40">
          &copy; {{ new Date().getFullYear() }} Projeto. Todos os direitos reservados.
        </p>
        <div class="flex items-center gap-6">
          <a href="#" class="text-sm text-white/40 transition-colors hover:text-white/70">Termos</a>
          <a href="#" class="text-sm text-white/40 transition-colors hover:text-white/70">Privacidade</a>
          <a href="#" class="text-sm text-white/40 transition-colors hover:text-white/70">Contato</a>
        </div>
      </div>
    </footer>
  </div>
</template>