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
         HERO — Greener
         ════════════════════════════════════════════════════════════════ -->
    <section class="hero-bg relative flex min-h-[90vh] items-center justify-center overflow-hidden px-4 pt-16 pb-24">
      <!-- Bolhas / Blobs decorativos animados (tema verde/sustentável) -->
      <div class="blob w-72 h-72 top-[-5%] left-[-5%] bg-emerald-500/30 animate-float" />
      <div class="blob w-96 h-96 top-[10%] right-[-10%] bg-green-500/20 animate-float-delayed" />
      <div class="blob w-80 h-80 bottom-[5%] left-[20%] bg-teal-500/20 animate-float-slow" />
      <div class="blob w-64 h-64 bottom-[20%] right-[15%] bg-lime-500/20 animate-float" />

      <!-- Shapes decorativas flutuantes -->
      <div class="absolute w-16 h-16 border-2 border-emerald-400/20 rounded-2xl top-[20%] left-[12%] rotate-12 animate-float hidden lg:block" />
      <div class="absolute w-12 h-12 border-2 border-green-400/20 rounded-full top-[60%] left-[8%] animate-float-delayed hidden lg:block" />
      <div class="absolute w-14 h-14 border-2 border-teal-400/20 rounded-xl bottom-[30%] right-[10%] -rotate-12 animate-float-slow hidden lg:block" />
      <div class="absolute w-10 h-10 border-2 border-lime-400/20 rounded-full top-[30%] right-[12%] animate-float hidden lg:block" />

      <div class="relative z-10 mx-auto max-w-5xl text-center">
        <!-- Badge -->
        <div class="mb-8 reveal">
          <span class="glass inline-flex items-center gap-2 rounded-full px-5 py-2 text-sm font-medium text-white/80">
            <span class="h-2 w-2 rounded-full bg-emerald-400 animate-pulse-glow" />
            🌿 Ferramenta de métricas ambientais
          </span>
        </div>

        <!-- Título -->
        <h1 class="reveal reveal-delay-1 text-5xl leading-tight font-bold tracking-tight sm:text-6xl md:text-7xl lg:text-8xl">
          <span class="text-gradient-hero">Medindo o impacto</span><br />
          <span class="text-white">ambiental do software</span>
        </h1>

        <!-- Descrição -->
        <p class="reveal reveal-delay-2 mx-auto mt-6 max-w-2xl text-lg leading-relaxed text-white/60 sm:text-xl">
          O Greener coleta métricas de consumo de energia e traduz o uso de recursos
          (CPU, RAM) em dados de impacto ambiental — Watts consumidos e intensidade
          de carbono — ajudando desenvolvedores a reduzir a pegada ecológica de suas aplicações.
        </p>

        <!-- CTAs -->
        <div class="reveal reveal-delay-3 mt-10 flex flex-wrap items-center justify-center gap-4">
          <UButton
            label="Explorar projeto"
            to="#features"
            size="xl"
            color="emerald"
            variant="solid"
            class="animate-pulse-glow rounded-full px-8 shadow-lg shadow-emerald-500/25"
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
            <p class="text-3xl font-bold text-white">CPU</p>
            <p class="text-sm text-white/50">Métricas em tempo real</p>
          </div>
          <div class="h-10 w-px bg-white/10" />
          <div class="text-center">
            <p class="text-3xl font-bold text-white">RAM</p>
            <p class="text-sm text-white/50">Consumo em GB</p>
          </div>
          <div class="h-10 w-px bg-white/10" />
          <div class="text-center">
            <p class="text-3xl font-bold text-white">CO₂</p>
            <p class="text-sm text-white/50">Intensidade de carbono</p>
          </div>
        </div>
      </div>
    </section>

    <!-- ════════════════════════════════════════════════════════════════
         FEATURES / FUNCIONALIDADES — Greener
         ════════════════════════════════════════════════════════════════ -->
    <section id="features" class="relative px-4 py-24 sm:py-32">
      <!-- Background sutil (tema verde) -->
      <div class="blob w-[60vw] h-[60vw] top-[-20%] right-[-20%] bg-emerald-500/5" />
      <div class="blob w-[50vw] h-[50vw] bottom-[-20%] left-[-15%] bg-green-500/5" />

      <div class="relative z-10 mx-auto max-w-7xl">
        <div class="mx-auto max-w-2xl text-center">
          <p class="reveal text-xs font-semibold uppercase tracking-widest text-emerald-400">
            Funcionalidades
          </p>
          <h2 class="reveal reveal-delay-1 mt-4 text-4xl font-bold tracking-tight sm:text-5xl">
            Mapeie o impacto
            <span class="text-gradient">ambiental do seu software</span>
          </h2>
          <p class="reveal reveal-delay-2 mt-4 text-lg text-muted">
            Quatro entidades principais que transformam dados de infraestrutura
            em métricas de energia e carbono, de forma simples e precisa.
          </p>
        </div>

        <div class="mt-20 grid gap-6 sm:grid-cols-2 lg:grid-cols-3">
          <!-- Card 1: Zone -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-1">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-emerald-500/15 text-emerald-400">
              <span class="i-lucide-globe text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">Zone</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Representa a região geográfica da infraestrutura, contendo o índice
              de intensidade de carbono da grade elétrica local.
            </p>
          </div>

          <!-- Card 2: Machine -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-2">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-green-500/15 text-green-400">
              <span class="i-lucide-server text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">Machine</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Representa o hardware físico ou virtual, detalhando o consumo basal
              (idle) e o consumo em carga máxima (Watts).
            </p>
          </div>

          <!-- Card 3: App -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-3">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-teal-500/15 text-teal-400">
              <span class="i-lucide-monitor text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">App</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Representa a aplicação de software sendo monitorada e sua respectiva
              instância vinculada à infraestrutura.
            </p>
          </div>

          <!-- Card 4: ResourceUsage -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-1">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-lime-500/15 text-lime-400">
              <span class="i-lucide-chart-line text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">ResourceUsage</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Captura o consumo instantâneo de recursos: CPU em % e RAM em GB,
              traduzidos em energia (Watts) e impacto ambiental (CO₂).
            </p>
          </div>

          <!-- Card 5: Tecnologias -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-2">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-emerald-500/15 text-emerald-400">
              <span class="i-lucide-code-2 text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">Java 25 + Spring Boot</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Backend construído com Java 25 e Spring Boot 4.0.6, usando Gradle
              como gerenciador de dependências.
            </p>
          </div>

          <!-- Card 6: GraalVM -->
          <div class="glass rounded-2xl p-8 card-hover reveal reveal-delay-3">
            <div class="flex h-14 w-14 items-center justify-center rounded-xl bg-green-500/15 text-green-400">
              <span class="i-lucide-battery-charging text-2xl" />
            </div>
            <h3 class="mt-6 text-xl font-semibold text-white">GraalVM Native Image</h3>
            <p class="mt-3 leading-relaxed text-white/60">
              Suporte para compilação nativa com GraalVM, proporcionando
              inicialização ultrarrápida e menor consumo de memória.
            </p>
          </div>
        </div>
      </div>
    </section>

    <!-- ════════════════════════════════════════════════════════════════
         OBJETIVO
         ════════════════════════════════════════════════════════════════ -->
    <section class="relative px-4 py-24 sm:py-28">
      <div class="absolute inset-0 bg-gradient-to-b from-transparent via-emerald-500/5 to-transparent" />
      <div class="relative z-10 mx-auto max-w-7xl">
        <div class="mx-auto max-w-3xl text-center">
          <div class="reveal">
            <p class="text-xs font-semibold uppercase tracking-widest text-emerald-400">
              Objetivo
            </p>
            <h2 class="reveal reveal-delay-1 mt-4 text-4xl font-bold tracking-tight sm:text-5xl">
              Engenharia de software
              <span class="text-gradient">sustentável</span>
            </h2>
            <p class="reveal reveal-delay-2 mt-6 text-lg text-white/60 leading-relaxed">
              No cenário atual de computação em nuvem e grandes centros de dados,
              a eficiência energética tornou-se um pilar fundamental da engenharia
              de software sustentável. O Greener permite o mapeamento do consumo
              de recursos (CPU, RAM) e sua tradução em métricas de energia (Watts)
              e impacto ambiental (Intensidade de Carbono).
            </p>
          </div>
        </div>
      </div>
    </section>

    <!-- ════════════════════════════════════════════════════════════════
         COMO EXECUTAR
         ════════════════════════════════════════════════════════════════ -->
    <section class="relative px-4 py-24 sm:py-28">
      <div class="absolute inset-0 bg-gradient-to-b from-transparent via-green-500/5 to-transparent" />
      <div class="relative z-10 mx-auto max-w-7xl">
        <div class="mx-auto max-w-3xl text-center">
          <div class="reveal">
            <p class="text-xs font-semibold uppercase tracking-widest text-emerald-400">
              Como executar
            </p>
            <h2 class="reveal reveal-delay-1 mt-4 text-4xl font-bold tracking-tight sm:text-5xl">
              <span class="text-gradient">Pronto para começar?</span>
            </h2>
            <div class="reveal reveal-delay-2 mt-8 grid gap-4 sm:grid-cols-2">
              <div class="glass rounded-2xl p-6 text-left">
                <h3 class="text-lg font-semibold text-white mb-2">Pré-requisitos</h3>
                <ul class="text-white/60 space-y-1 text-sm">
                  <li class="flex items-center gap-2"><span class="i-lucide-check text-emerald-400" /> JDK 25</li>
                  <li class="flex items-center gap-2"><span class="i-lucide-check text-emerald-400" /> Gradle (ou use o gradlew)</li>
                </ul>
              </div>
              <div class="glass rounded-2xl p-6 text-left">
                <h3 class="text-lg font-semibold text-white mb-2">Comandos</h3>
                <code class="text-sm text-emerald-300 block bg-black/30 rounded-lg p-3 mt-2 font-mono">
                  ./gradlew bootRun<br />
                  ./gradlew nativeCompile
                </code>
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
        style="background: linear-gradient(135deg, #0a2e1a, #0f172a, #0a1f15, #0d2818); background-size: 400% 400%;"
      />
      <div class="absolute inset-0 bg-gradient-to-t from-black/30 to-transparent" />

      <!-- Blobs -->
      <div class="blob w-80 h-80 top-[-10%] left-[10%] bg-emerald-500/20 animate-float" />
      <div class="blob w-96 h-96 bottom-[-15%] right-[5%] bg-green-500/15 animate-float-delayed" />

      <div class="relative z-10 mx-auto max-w-4xl text-center">
        <h2 class="reveal text-4xl font-bold tracking-tight sm:text-5xl lg:text-6xl">
          <span class="text-white">Por um mundo</span><br />
          <span class="text-gradient-hero">mais verde</span> 🌍
        </h2>

        <p class="reveal reveal-delay-1 mx-auto mt-6 max-w-2xl text-lg text-white/60 sm:text-xl">
          Junte-se a nós na missão de tornar o software mais eficiente e
          sustentável. Cada watt economizado faz a diferença.
        </p>

        <div class="reveal reveal-delay-2 mt-10 flex flex-wrap items-center justify-center gap-4">
          <UButton
            label="Ver no GitHub"
            size="xl"
            color="emerald"
            variant="solid"
            class="rounded-full px-10 py-3 shadow-lg shadow-emerald-500/30 animate-pulse-glow text-base"
            trailing-icon="i-lucide-github"
            to="#"
          />
          <UButton
            label="Documentação"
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
          &copy; {{ new Date().getFullYear() }} Greener — Para um mundo mais verde. Todos os direitos reservados.
        </p>
        <div class="flex items-center gap-6">
          <a href="#" class="text-sm text-white/40 transition-colors hover:text-white/70">Licença</a>
          <a href="#" class="text-sm text-white/40 transition-colors hover:text-white/70">GitHub</a>
          <a href="#" class="text-sm text-white/40 transition-colors hover:text-white/70">Contato</a>
        </div>
      </div>
    </footer>
  </div>
</template>