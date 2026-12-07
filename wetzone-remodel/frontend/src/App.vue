<script setup>
import { reactive, ref } from 'vue'

const services = [
  { number: '01', title: '拆除工程', description: '依照現場需求安排拆除與清運，為後續施工做好準備。' },
  { number: '02', title: '防水工程', description: '針對浴室、陽台等空間處理防水與滲漏問題。' },
  { number: '03', title: '泥作工程', description: '包含打底、砌作、貼磚與各式泥作修繕。' },
  { number: '04', title: '室內裝潢', description: '依照空間狀況規劃施工，讓居家機能與風格更合用。' },
  { number: '05', title: '油漆工程', description: '牆面整理、補土與重新上漆，改善空間整體觀感。' },
  { number: '06', title: '水電工程', description: '水管、電路與設備的安裝、更新及修繕。' },
  { number: '07', title: '廚房整修', description: '廚房局部翻新、設備更新與空間調整。' },
]

const projects = [
  { image: '102326_0.jpg', category: '室內整修', title: '明亮居家空間整理' },
  { image: '102330_0.jpg', category: '裝潢工程', title: '室內牆面與細節施工' },
  { image: '102324_0.jpg', category: '拆除與整修', title: '施工現場整理' },
  { image: '102505_0.jpg', category: '地坪工程', title: '地坪修整施工' },
  { image: 'S__25354319_0.jpg', category: '防水與泥作', title: '浴室磁磚施工' },
  { image: 'S__25354321_0.jpg', category: '泥作工程', title: '浴室泥作施工' },
]

const serviceOptions = services.map((service) => service.title)
const currentYear = new Date().getFullYear()
const apiBaseUrl = (import.meta.env.VITE_API_BASE_URL ?? "").replace(/\/+$/, "")
const form = reactive({
  name: '',
  phone: '',
  email: '',
  service: '',
  area: '',
  message: '',
  website: '',
})
const isSending = ref(false)
const feedback = ref({ type: '', text: '' })

async function submitInquiry() {
  feedback.value = { type: '', text: '' }
  isSending.value = true

  try {
    const response = await fetch(`${apiBaseUrl}/api/contact`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ ...form }),
    })

    if (!response.ok) {
      throw new Error('服務暫時無法使用，請稍後再試。')
    }

    feedback.value = { type: 'success', text: '需求已送出，謝謝您！我們會盡快與您聯繫。' }
    Object.assign(form, {
      name: '', phone: '', email: '', service: '', area: '', message: '', website: '',
    })
  } catch {
    feedback.value = {
      type: 'error',
      text: '目前尚未連接聯絡表單服務，請稍後再試。',
    }
  } finally {
    isSending.value = false
  }
}
</script>

<template>
  <div>
    <header class="site-header">
      <a class="brand" href="#top" aria-label="回到首頁">
        <span class="brand-mark" aria-hidden="true">W</span>
        <span class="brand-copy">
          <strong>居家工程整修</strong>
          <small>WETZONE REMODEL</small>
        </span>
      </a>
      <nav class="main-nav" aria-label="主要導覽">
        <a href="#services">服務項目</a>
        <a href="#projects">施工案例</a>
        <a href="#contact">聯絡我們</a>
      </nav>
      <a class="header-cta" href="#contact">預約現場評估 <span aria-hidden="true">↗</span></a>
    </header>

    <main>
      <section id="top" class="hero">
        <div class="hero-image" role="img" aria-label="室內整修完工案例照片"></div>
        <div class="hero-shade"></div>
        <div class="hero-content page-width">
          <p class="eyebrow hero-eyebrow"><span></span> 從施工到收尾，為空間好好整理</p>
          <h1>家的每個角落，<br />都值得<span>重新整理。</span></h1>
          <p class="hero-description">拆除、防水、泥作、裝潢、油漆、水電與廚房整修，<br class="desktop-break" />依照現場需求，安排合適的施工方式。</p>
          <div class="hero-actions">
            <a class="button button-primary" href="#contact">說說您的需求 <span aria-hidden="true">→</span></a>
            <a class="button button-ghost" href="#projects">看看施工案例</a>
          </div>
          <div class="hero-note"><span class="note-line"></span> 居家修繕與空間整修服務</div>
        </div>
        <a class="scroll-cue" href="#services"><span></span> 向下探索</a>
      </section>

      <section id="services" class="section services-section">
        <div class="page-width">
          <div class="section-heading">
            <div>
              <p class="eyebrow"><span></span> WHAT WE DO</p>
              <h2>從基礎工程到<br class="mobile-break" />空間煥新，一次規劃。</h2>
            </div>
            <p class="section-intro">不論是局部修繕或整體翻新，先了解現場與您的想法，再討論施工內容與安排。</p>
          </div>
          <div class="service-grid">
            <article v-for="service in services" :key="service.number" class="service-card">
              <span class="service-number">{{ service.number }}</span>
              <div class="service-arrow" aria-hidden="true">↗</div>
              <h3>{{ service.title }}</h3>
              <p>{{ service.description }}</p>
            </article>
          </div>
        </div>
      </section>

      <section id="projects" class="section projects-section">
        <div class="page-width">
          <div class="section-heading projects-heading">
            <div>
              <p class="eyebrow"><span></span> WORK IN PROGRESS</p>
              <h2>把施工細節，<br class="mobile-break" />留在每一個案例裡。</h2>
            </div>
            <p class="section-intro">以下照片取自現有施工素材。實際服務內容與工法，依現場狀況討論確認。</p>
          </div>
          <div class="project-grid">
            <article v-for="(project, index) in projects" :key="project.image" class="project-card" :class="{ 'project-featured': index === 0 || index === 4 }">
              <div class="project-image-wrap">
                <img :src="`/image/${project.image}`" :alt="project.title" loading="lazy" />
                <span class="project-index">0{{ index + 1 }}</span>
              </div>
              <div class="project-caption">
                <span>{{ project.category }}</span>
                <h3>{{ project.title }}</h3>
              </div>
            </article>
          </div>
          <p class="gallery-note">施工照片為現場紀錄，依個案條件與施工階段呈現。</p>
        </div>
      </section>

      <section class="process-section">
        <div class="page-width process-inner">
          <div class="process-title">
            <p class="eyebrow eyebrow-light"><span></span> HOW IT WORKS</p>
            <h2>清楚溝通，<br />讓施工更安心。</h2>
            <p>先從需求開始，逐步確認施作方式與安排。</p>
          </div>
          <div class="process-steps">
            <article class="process-step">
              <span>01</span>
              <div><h3>提出需求</h3><p>告訴我們施工項目、地區與現場狀況。</p></div>
            </article>
            <article class="process-step">
              <span>02</span>
              <div><h3>現場了解</h3><p>依案件內容進一步確認施作範圍與細節。</p></div>
            </article>
            <article class="process-step">
              <span>03</span>
              <div><h3>安排施工</h3><p>確認工項與時程後，安排後續施工。</p></div>
            </article>
          </div>
        </div>
      </section>

      <section id="contact" class="section contact-section">
        <div class="page-width contact-layout">
          <div class="contact-copy">
            <p class="eyebrow"><span></span> GET IN TOUCH</p>
            <h2>準備開始整理<br />您的空間了嗎？</h2>
            <p>留下聯絡方式與需求，我們會依照您提供的資訊回覆。</p>
            <div class="contact-highlight">
              <span class="contact-highlight-icon" aria-hidden="true">✳</span>
              <span>描述越清楚，越容易掌握需要討論的施工內容。</span>
            </div>
          </div>
          <form class="contact-form" @submit.prevent="submitInquiry">
            <div class="form-heading">
              <span>PROJECT INQUIRY</span>
              <h3>填寫施工需求</h3>
            </div>
            <div class="form-row">
              <label>姓名 <span>*</span><input v-model.trim="form.name" name="name" autocomplete="name" required maxlength="80" placeholder="怎麼稱呼您？" /></label>
              <label>聯絡電話 <span>*</span><input v-model.trim="form.phone" name="phone" type="tel" autocomplete="tel" required maxlength="30" placeholder="方便聯絡的電話" /></label>
            </div>
            <div class="form-row">
              <label>電子信箱<input v-model.trim="form.email" name="email" type="email" autocomplete="email" maxlength="160" placeholder="選填" /></label>
              <label>施工地區<input v-model.trim="form.area" name="area" autocomplete="address-level1" maxlength="100" placeholder="例如：台北市大安區" /></label>
            </div>
            <label>想詢問的項目 <span>*</span>
              <select v-model="form.service" name="service" required>
                <option disabled value="">請選擇服務項目</option>
                <option v-for="service in serviceOptions" :key="service" :value="service">{{ service }}</option>
                <option value="其他">其他／尚未確定</option>
              </select>
            </label>
            <label>需求說明 <span>*</span><textarea v-model.trim="form.message" name="message" required minlength="8" maxlength="2000" rows="4" placeholder="請簡單描述想施作的地方、目前狀況或希望的時間。"></textarea></label>
            <label class="honeypot" aria-hidden="true">Website<input v-model="form.website" name="website" tabindex="-1" autocomplete="off" /></label>
            <p class="privacy-note">送出後，您提供的資料將用於回覆本次施工詢問。</p>
            <button class="button button-submit" type="submit" :disabled="isSending">
              {{ isSending ? '送出中…' : '送出需求' }} <span aria-hidden="true">→</span>
            </button>
            <p v-if="feedback.text" class="form-feedback" :class="`feedback-${feedback.type}`" role="status">{{ feedback.text }}</p>
          </form>
        </div>
      </section>
    </main>

    <footer class="site-footer">
      <div class="page-width footer-inner">
        <a class="brand brand-footer" href="#top">
          <span class="brand-mark" aria-hidden="true">W</span>
          <span class="brand-copy"><strong>居家工程整修</strong><small>WETZONE REMODEL</small></span>
        </a>
        <p>居家修繕・空間整修・工程施工</p>
        <a class="back-to-top" href="#top">回到頁首 ↑</a>
      </div>
      <div class="page-width footer-bottom"><span>© {{ currentYear }} Wetzone Remodel</span><span>拆除・防水・泥作・裝潢・油漆・水電・廚房</span></div>
    </footer>
  </div>
</template>