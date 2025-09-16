<template>
  <div class="home">
    <!-- Floating heart background -->
    <div class="floating-hearts">
      <div class="heart" v-for="n in 12" :key="n" :style="getHeartStyle(n)">💖</div>
    </div>
    
    <div class="container">
      <!-- Hero section -->
      <div class="hero-section">
        <div class="hero-content">
          <div class="logo-container">
            <div class="logo-heart">💕</div>
            <h1 class="title">
              <span class="title-main">Serendipity’s AI Romance Master</span>
              <span class="title-subtitle">AI Romance Assistant</span>
            </h1>
          </div>
          <p class="subtitle">
            <span class="subtitle-icon">✨</span>
            Let AI be your trusted romance advisor
            <span class="subtitle-icon">✨</span>
          </p>
          <div class="hero-decoration">
            <div class="decoration-line"></div>
            <div class="decoration-heart">💝</div>
            <div class="decoration-line"></div>
          </div>
        </div>
      </div>
      
      <!-- App grid -->
      <div class="apps-grid">
        <div class="app-card love-card" @click="goToLoveApp">
          <div class="card-glow"></div>
          <div class="app-icon love-icon">
            <div class="icon-container">
              💕
              <div class="icon-sparkle">✨</div>
            </div>
          </div>
          <h3 class="app-title">AI Romance Master</h3>
          <p class="app-description">
            A professional romance counsel assistant offering heartfelt advice and dating tips to make your love life sweeter
          </p>
          <div class="app-features">
            <span class="feature-tag">💌 Emotional Counseling</span>
            <span class="feature-tag">💐 Dating Tips</span>
            <span class="feature-tag">💖 Relationship Care</span>
          </div>
          <button class="btn btn-love">
            <span class="btn-icon">💕</span>
            Start Romantic Chat
            <span class="btn-sparkle">✨</span>
          </button>
        </div>
        
        <div class="app-card manus-card" @click="goToManusApp">
          <div class="card-glow"></div>
          <div class="app-icon manus-icon">
            <div class="icon-container">
              🤖
              <div class="icon-sparkle">⚡</div>
            </div>
          </div>
          <h3 class="app-title">AI Super Agent</h3>
          <p class="app-description">
            A powerful AI assistant to help with diverse questions and tasks, delivering professional, intelligent solutions
          </p>
          <div class="app-features">
            <span class="feature-tag">🧠 Smart Q&A</span>
            <span class="feature-tag">📝 Task Assistant</span>
            <span class="feature-tag">🔍 Knowledge Search</span>
          </div>
          <button class="btn btn-smart">
            <span class="btn-icon">🤖</span>
            Start Smart Chat
            <span class="btn-sparkle">⚡</span>
          </button>
        </div>
      </div>
      
      <!-- Features section -->
      <div class="features">
        <div class="features-header">
          <h2 class="features-title">
            <span class="title-decoration">💎</span>
            Why Choose Us
            <span class="title-decoration">💎</span>
          </h2>
          <p class="features-subtitle">Experience unprecedented AI-powered services</p>
        </div>
        
        <div class="features-grid">
          <div class="feature">
            <div class="feature-icon">⚡</div>
            <h4>Real-time Chat</h4>
            <p>Real-time streaming via SSE for more natural and fluid conversation</p>
            <div class="feature-glow"></div>
          </div>
          <div class="feature">
            <div class="feature-icon">🎯</div>
            <h4>Professional Intelligence</h4>
            <p>Scenario-optimized AI models provide precise, professional experiences</p>
            <div class="feature-glow"></div>
          </div>
          <div class="feature">
            <div class="feature-icon">🔒</div>
            <h4>Secure & Reliable</h4>
            <p>Strict protection of your privacy and data so you can use with confidence</p>
            <div class="feature-glow"></div>
          </div>
        </div>
      </div>
      
      <!-- Bottom decoration -->
      <div class="bottom-decoration">
        <div class="decoration-hearts">
          <span class="deco-heart">💕</span>
          <span class="deco-heart">💖</span>
          <span class="deco-heart">💝</span>
          <span class="deco-heart">💗</span>
          <span class="deco-heart">💓</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Home',
  methods: {
    goToLoveApp() {
      this.$router.push('/love-app')
    },
    goToManusApp() {
      this.$router.push('/manus-app')
    },
    getHeartStyle(index) {
      const delay = Math.random() * 5;
      const duration = 8 + Math.random() * 4;
      const left = Math.random() * 100;
      const size = 0.8 + Math.random() * 0.4;
      
      return {
        left: `${left}%`,
        animationDelay: `${delay}s`,
        animationDuration: `${duration}s`,
        fontSize: `${size}rem`,
        opacity: 0.1 + Math.random() * 0.2
      }
    }
  }
}
</script>

<style scoped>
.home {
  min-height: 100vh;
  padding: var(--space-2xl) 0;
  position: relative;
  overflow: hidden;
}

/* 浮动爱心背景 */
.floating-hearts {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 1;
}

.heart {
  position: absolute;
  animation: floatUp linear infinite;
  user-select: none;
}

@keyframes floatUp {
  0% {
    transform: translateY(100vh) rotate(0deg);
    opacity: 0;
  }
  10% {
    opacity: 1;
  }
  90% {
    opacity: 1;
  }
  100% {
    transform: translateY(-100px) rotate(360deg);
    opacity: 0;
  }
}

/* 英雄区域 */
.hero-section {
  text-align: center;
  margin-bottom: var(--space-2xl);
  position: relative;
  z-index: 2;
}

.hero-content {
  animation: fadeInUp 1s ease;
}

.logo-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-bottom: var(--space-xl);
}

.logo-heart {
  font-size: 4rem;
  margin-bottom: var(--space-md);
  animation: pulse 2s infinite;
  filter: drop-shadow(0 0 20px rgba(255, 107, 157, 0.5));
}

.title {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: var(--space-sm);
  background: rgba(0, 0, 0, 0.25);
  padding: var(--space-sm) var(--space-md);
  border-radius: var(--radius-lg);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.2);
}

.title-main {
  font-size: 4rem;
  font-weight: 800;
  color: var(--text-white);
  text-shadow: 0 3px 10px rgba(0, 0, 0, 0.45), 0 1px 2px rgba(0, 0, 0, 0.25);
  margin: 0;
}

.title-subtitle {
  font-size: 1.5rem;
  font-weight: 400;
  color: var(--text-white);
  opacity: 0.9;
  margin: 0;
}

.subtitle {
  font-size: 1.4rem;
  color: var(--text-white);
  margin-bottom: var(--space-lg);
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--space-sm);
  opacity: 0.95;
}

.subtitle-icon {
  animation: sparkle 2s infinite alternate;
}

@keyframes sparkle {
  0% { transform: scale(1) rotate(0deg); }
  100% { transform: scale(1.2) rotate(180deg); }
}

.hero-decoration {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--space-md);
  margin-top: var(--space-lg);
}

.decoration-line {
  width: 60px;
  height: 2px;
  background: var(--gradient-primary);
  border-radius: 1px;
}

.decoration-heart {
  font-size: 1.5rem;
  animation: heartBeat 1.5s infinite;
}

@keyframes heartBeat {
  0%, 100% { transform: scale(1); }
  50% { transform: scale(1.1); }
}

/* 应用网格 */
.apps-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: var(--space-2xl);
  margin-bottom: var(--space-2xl);
  position: relative;
  z-index: 2;
}

.app-card {
  padding: var(--space-2xl);
  text-align: center;
  cursor: pointer;
  transition: all 0.4s cubic-bezier(0.4, 0, 0.2, 1);
  position: relative;
  overflow: hidden;
  border-radius: var(--radius-xl);
  background: var(--bg-overlay);
  backdrop-filter: blur(20px);
  border: 2px solid rgba(255, 255, 255, 0.2);
}

.app-card:hover {
  transform: translateY(-15px) scale(1.02);
  box-shadow: var(--shadow-lg);
}

.card-glow {
  position: absolute;
  top: -50%;
  left: -50%;
  width: 200%;
  height: 200%;
  background: radial-gradient(circle, rgba(255, 107, 157, 0.1) 0%, transparent 70%);
  opacity: 0;
  transition: opacity 0.4s ease;
}

.app-card:hover .card-glow {
  opacity: 1;
}

.love-card {
  border-color: rgba(255, 107, 157, 0.3);
}

.love-card:hover {
  border-color: var(--primary-pink);
  box-shadow: 0 20px 60px rgba(255, 107, 157, 0.3);
}

.manus-card {
  border-color: rgba(240, 147, 251, 0.3);
}

.manus-card:hover {
  border-color: var(--secondary-pink);
  box-shadow: 0 20px 60px rgba(240, 147, 251, 0.3);
}

.app-icon {
  margin-bottom: var(--space-lg);
  position: relative;
}

.icon-container {
  position: relative;
  display: inline-block;
  font-size: 5rem;
  animation: float 3s ease-in-out infinite;
}

.icon-sparkle {
  position: absolute;
  top: -10px;
  right: -10px;
  font-size: 1.5rem;
  animation: sparkle 2s infinite;
}

@keyframes float {
  0%, 100% { transform: translateY(0px); }
  50% { transform: translateY(-10px); }
}

.love-icon .icon-container {
  filter: drop-shadow(0 8px 16px rgba(255, 107, 157, 0.4));
}

.manus-icon .icon-container {
  filter: drop-shadow(0 8px 16px rgba(240, 147, 251, 0.4));
}

.app-title {
  font-size: 2rem;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: var(--space-md);
  background: var(--gradient-primary);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.app-description {
  font-size: 1.1rem;
  color: var(--text-secondary);
  line-height: 1.7;
  margin-bottom: var(--space-lg);
}

.app-features {
  display: flex;
  flex-wrap: wrap;
  gap: var(--space-sm);
  justify-content: center;
  margin-bottom: var(--space-xl);
}

.feature-tag {
  padding: var(--space-xs) var(--space-md);
  background: var(--gradient-soft);
  border-radius: var(--radius-xl);
  font-size: 0.9rem;
  color: var(--primary-pink);
  font-weight: 500;
  border: 1px solid rgba(255, 107, 157, 0.2);
}

.btn-love {
  background: var(--gradient-primary);
  color: var(--text-white);
  border: none;
  padding: var(--space-md) var(--space-xl);
  border-radius: var(--radius-xl);
  font-size: 1.1rem;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--space-sm);
  margin: 0 auto;
}

.btn-smart {
  background: var(--gradient-secondary);
  color: var(--text-white);
  border: none;
  padding: var(--space-md) var(--space-xl);
  border-radius: var(--radius-xl);
  font-size: 1.1rem;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--space-sm);
  margin: 0 auto;
}

.btn-love:hover,
.btn-smart:hover {
  transform: translateY(-3px);
  box-shadow: 0 10px 30px rgba(255, 107, 157, 0.4);
}

.btn-sparkle {
  animation: sparkle 1.5s infinite;
}

/* 特性展示 */
.features {
  position: relative;
  z-index: 2;
}

.features-header {
  text-align: center;
  margin-bottom: var(--space-2xl);
}

.features-title {
  font-size: 2.5rem;
  font-weight: 700;
  color: var(--text-white);
  margin-bottom: var(--space-md);
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--space-md);
}

.title-decoration {
  animation: sparkle 2s infinite alternate;
}

.features-subtitle {
  font-size: 1.2rem;
  color: rgba(255, 255, 255, 0.8);
  margin: 0;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: var(--space-xl);
}

.feature {
  text-align: center;
  padding: var(--space-xl);
  background: var(--bg-glass);
  border-radius: var(--radius-lg);
  backdrop-filter: blur(20px);
  border: 1px solid rgba(255, 255, 255, 0.2);
  transition: all 0.3s ease;
  position: relative;
  overflow: hidden;
}

.feature:hover {
  transform: translateY(-5px);
  border-color: rgba(255, 107, 157, 0.4);
}

.feature-glow {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: radial-gradient(circle at center, rgba(255, 107, 157, 0.1) 0%, transparent 70%);
  opacity: 0;
  transition: opacity 0.3s ease;
}

.feature:hover .feature-glow {
  opacity: 1;
}

.feature-icon {
  font-size: 3rem;
  margin-bottom: var(--space-md);
  display: block;
  filter: drop-shadow(0 4px 8px rgba(255, 107, 157, 0.3));
}

.feature h4 {
  font-size: 1.5rem;
  font-weight: 600;
  color: var(--text-white);
  margin-bottom: var(--space-md);
}

.feature p {
  font-size: 1rem;
  color: rgba(255, 255, 255, 0.8);
  line-height: 1.6;
  margin: 0;
}

/* 底部装饰 */
.bottom-decoration {
  text-align: center;
  margin-top: var(--space-2xl);
  position: relative;
  z-index: 2;
}

.decoration-hearts {
  display: flex;
  justify-content: center;
  gap: var(--space-lg);
}

.deco-heart {
  font-size: 2rem;
  animation: heartBeat 2s infinite;
  animation-delay: calc(var(--i) * 0.2s);
  opacity: 0.6;
}

.deco-heart:nth-child(1) { --i: 0; }
.deco-heart:nth-child(2) { --i: 1; }
.deco-heart:nth-child(3) { --i: 2; }
.deco-heart:nth-child(4) { --i: 3; }
.deco-heart:nth-child(5) { --i: 4; }

/* 响应式设计 */
@media (max-width: 1200px) {
  .apps-grid {
    grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
    gap: var(--space-xl);
  }
}

@media (max-width: 768px) {
  .home {
    padding: var(--space-xl) 0;
  }
  
  .title-main {
    font-size: 2.5rem;
  }
  
  .title-subtitle {
    font-size: 1.2rem;
  }
  
  .subtitle {
    font-size: 1.1rem;
    flex-direction: column;
    gap: var(--space-xs);
  }
  
  .apps-grid {
    grid-template-columns: 1fr;
    gap: var(--space-lg);
  }
  
  .app-card {
    padding: var(--space-xl);
  }
  
  .features-grid {
    grid-template-columns: 1fr;
    gap: var(--space-lg);
  }
  
  .features-title {
    font-size: 2rem;
    flex-direction: column;
    gap: var(--space-sm);
  }
  
  .decoration-hearts {
    gap: var(--space-md);
  }
  
  .deco-heart {
    font-size: 1.5rem;
  }
}

@media (max-width: 480px) {
  .app-card {
    padding: var(--space-lg);
  }
  
  .icon-container {
    font-size: 4rem;
  }
  
  .app-title {
    font-size: 1.6rem;
  }
  
  .app-features {
    flex-direction: column;
    align-items: center;
  }
  
  .feature {
    padding: var(--space-lg);
  }
}

/* 平板适配 */
@media (min-width: 769px) and (max-width: 1024px) {
  .apps-grid {
    grid-template-columns: repeat(auto-fit, minmax(380px, 1fr));
  }
  
  .features-grid {
    grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  }
}

/* 减少动画偏好 */
@media (prefers-reduced-motion: reduce) {
  .heart,
  .logo-heart,
  .subtitle-icon,
  .decoration-heart,
  .icon-container,
  .icon-sparkle,
  .btn-sparkle,
  .title-decoration,
  .deco-heart {
    animation: none;
  }
  
  .app-card:hover {
    transform: translateY(-5px);
  }
}
</style>