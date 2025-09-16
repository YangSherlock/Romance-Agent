<template>
  <div class="chat-container">
    <!-- Chat header -->
    <div class="chat-header">
      <div class="header-content">
        <button class="back-btn" @click="goBack">
          ← Back
        </button>
        <div class="chat-info">
          <h2>🤖 AI Super Agent</h2>
          <p>A powerful AI assistant, always at your service</p>
        </div>

      </div>
    </div>

    <!-- Chat messages area -->
    <div class="chat-messages" ref="messagesContainer">
      <div class="welcome-message">
        <div class="ai-avatar">🤖</div>
        <div class="message-content">
          <p>Hello! I'm the AI Super Agent, a powerful and capable AI assistant.</p>
          <p>I can help you with many tasks, including programming, writing, analysis, calculations, creativity, and more.</p>
          <p>Tell me what you need help with!</p>
        </div>
      </div>
      
      <div 
        v-for="(message, index) in messages" 
        :key="index" 
        class="message" 
        :class="message.type"
      >
        <div class="message-content">
          <p v-html="formatMessage(message.content)"></p>
          <span class="message-time">{{ formatTime(message.timestamp) }}</span>
        </div>
      </div>
      
      <!-- Loading indicator -->
      <div v-if="isLoading" class="message ai">
        <div class="message-content">
          <div class="typing-indicator">
            <span></span>
            <span></span>
            <span></span>
          </div>
        </div>
      </div>
    </div>

    <!-- Input area -->
    <div class="chat-input">
      <div class="input-group">
        <input 
          v-model="inputMessage" 
          @keyup.enter="sendMessage" 
          :disabled="isLoading"
          placeholder="Type your question..." 
          class="message-input"
        />
        <button 
          @click="sendMessage" 
          :disabled="isLoading || !inputMessage.trim()"
          class="send-btn"
        >
          {{ isLoading ? 'Sending...' : 'Send' }}
        </button>
      </div>
    </div>
  </div>
</template>

<script>
import { chatWithManus } from '../api/index.js'

export default {
  name: 'ManusApp',
  data() {
    return {
      messages: [],
      inputMessage: '',
      isLoading: false,
      isConnected: true,
      eventSource: null,
      currentAIMessage: ''
    }
  },
  beforeUnmount() {
    this.closeConnection()
  },
  methods: {
    sendMessage() {
      if (!this.inputMessage.trim() || this.isLoading) return
      
      const userMessage = {
        type: 'user',
        content: this.inputMessage.trim(),
        timestamp: new Date()
      }
      
      this.messages.push(userMessage)
      const messageToSend = this.inputMessage.trim()
      this.inputMessage = ''
      this.isLoading = true
      this.currentAIMessage = ''
      
      this.$nextTick(() => {
        this.scrollToBottom()
      })
      
      // Establish SSE connection
      this.connectSSE(messageToSend)
    },
    
    connectSSE(message) {
      try {
        this.eventSource = chatWithManus(message)
        
        this.eventSource.onopen = () => {
          console.log('Manus SSE connection established')
          this.isConnected = true
        }
        
        this.eventSource.onmessage = (event) => {
          try {
            const data = event.data
            
            if (data === '[DONE]' || data === 'data: [DONE]') {
              this.finishAIMessage()
              return
            }
            
            // Handle SSE data format
            let content = data
            if (data.startsWith('data: ')) {
              content = data.substring(6)
            }
            
            if (content && content !== '[DONE]') {
              // Accumulate AI reply content
              this.currentAIMessage += content
              
              // Update or add AI message
              this.updateAIMessage()
            }
            
          } catch (error) {
            console.error('Error parsing Manus SSE data:', error)
          }
        }
        
        this.eventSource.onerror = (error) => {
          console.error('Manus SSE connection error:', error)
          this.isConnected = false
          this.isLoading = false
          this.closeConnection()
        }
        
      } catch (error) {
        console.error('Failed to create Manus SSE connection:', error)
        this.isLoading = false
        this.isConnected = false
      }
    },
    
    updateAIMessage() {
      // Find the last AI message
      const lastMessage = this.messages[this.messages.length - 1]
      
      if (lastMessage && lastMessage.type === 'ai' && lastMessage.isStreaming) {
        // Update existing message
        lastMessage.content = this.currentAIMessage
      } else {
        // Add new AI message
        this.messages.push({
          type: 'ai',
          content: this.currentAIMessage,
          timestamp: new Date(),
          isStreaming: true
        })
      }
      
      this.$nextTick(() => {
        this.scrollToBottom()
      })
    },
    
    finishAIMessage() {
      const lastMessage = this.messages[this.messages.length - 1]
      if (lastMessage && lastMessage.type === 'ai') {
        lastMessage.isStreaming = false
      }
      
      this.isLoading = false
      this.closeConnection()
      
      this.$nextTick(() => {
        this.scrollToBottom()
      })
    },
    
    closeConnection() {
      if (this.eventSource) {
        this.eventSource.close()
        this.eventSource = null
      }
    },
    
    scrollToBottom() {
      const container = this.$refs.messagesContainer
      if (container) {
        container.scrollTop = container.scrollHeight
      }
    },
    
    formatMessage(content) {
      return content.replace(/\n/g, '<br>')
    },
    
    formatTime(timestamp) {
      return new Date(timestamp).toLocaleTimeString('en-US', {
        hour: '2-digit',
        minute: '2-digit'
      })
    },
    
    goBack() {
      this.closeConnection()
      this.$router.push('/')
    }
  }
}
</script>

<style scoped>
.chat-container {
  height: 100vh;
  display: flex;
  flex-direction: column;
  background: var(--gradient-secondary);
  position: relative;
}

.chat-header {
  padding: var(--space-lg);
  background: var(--bg-glass);
  backdrop-filter: blur(20px);
  border-bottom: 1px solid rgba(255, 255, 255, 0.2);
  position: relative;
  z-index: 10;
}

.header-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  max-width: 1200px;
  margin: 0 auto;
}

.back-btn {
  background: var(--bg-glass);
  border: 2px solid rgba(255, 255, 255, 0.3);
  color: var(--text-white);
  padding: var(--space-sm) var(--space-md);
  border-radius: var(--radius-xl);
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  gap: var(--space-xs);
}

.back-btn:hover {
  background: var(--secondary-blue);
  border-color: var(--secondary-blue);
  transform: translateY(-2px);
  box-shadow: var(--shadow-md);
}

.chat-info h2 {
  color: var(--text-white);
  margin: 0;
  font-size: 1.8rem;
  font-weight: 700;
  background: var(--gradient-secondary);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  filter: drop-shadow(0 2px 4px rgba(102, 126, 234, 0.3));
}

.chat-info p {
  color: rgba(255, 255, 255, 0.9);
  margin: var(--space-xs) 0 0 0;
  font-size: 1rem;
  font-weight: 400;
}



.chat-messages {
  flex: 1;
  overflow-y: auto;
  padding: var(--space-lg);
  background: rgba(255, 255, 255, 0.05);
  max-width: 1200px;
  margin: 0 auto;
  width: 100%;
  position: relative;
}

.welcome-message {
  display: flex;
  align-items: flex-start;
  margin-bottom: var(--space-2xl);
  padding: var(--space-xl);
  background: var(--bg-glass);
  border-radius: var(--radius-lg);
  backdrop-filter: blur(20px);
  border: 1px solid rgba(255, 255, 255, 0.2);
  animation: fadeInUp 0.6s ease;
  position: relative;
  overflow: hidden;
}

.welcome-message::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: radial-gradient(circle at top right, rgba(102, 126, 234, 0.1) 0%, transparent 50%);
  pointer-events: none;
}

.ai-avatar {
  font-size: 2.5rem;
  margin-right: var(--space-md);
  filter: drop-shadow(0 4px 8px rgba(102, 126, 234, 0.3));
  animation: pulse 2s infinite;
}

.welcome-message .message-content {
  color: var(--text-white);
  line-height: 1.7;
  position: relative;
  z-index: 1;
}

.welcome-message .message-content p {
  margin: 0 0 var(--space-sm) 0;
  font-size: 1.1rem;
}

.welcome-message .message-content p:last-child {
  margin-bottom: 0;
}

.message {
  margin-bottom: var(--space-lg);
  display: flex;
  align-items: flex-start;
  animation: fadeInUp 0.3s ease;
}

.message.user {
  justify-content: flex-end;
}

.message.ai {
  justify-content: flex-start;
}

.message-content {
  max-width: 70%;
  padding: var(--space-md) var(--space-lg);
  border-radius: var(--radius-xl);
  word-wrap: break-word;
  line-height: 1.6;
  position: relative;
  box-shadow: var(--shadow-sm);
  transition: all 0.3s ease;
}

.message-content:hover {
  transform: translateY(-1px);
  box-shadow: var(--shadow-md);
}

.message.user .message-content {
  background: var(--gradient-secondary);
  color: var(--text-white);
  border-bottom-right-radius: var(--radius-sm);
}

.message.ai .message-content {
  background: var(--bg-overlay);
  color: var(--text-primary);
  border-bottom-left-radius: var(--radius-sm);
  border: 1px solid rgba(102, 126, 234, 0.1);
}

.message-time {
  display: block;
  font-size: 0.8rem;
  opacity: 0.7;
  margin-top: var(--space-xs);
  font-weight: 400;
}

.typing-indicator {
  display: flex;
  align-items: center;
  padding: var(--space-md) var(--space-lg);
  background: var(--bg-overlay);
  border-radius: var(--radius-xl);
  border-bottom-left-radius: var(--radius-sm);
  max-width: 70%;
  margin-bottom: var(--space-lg);
  border: 1px solid rgba(102, 126, 234, 0.1);
  box-shadow: var(--shadow-sm);
}

.typing-indicator span {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: var(--secondary-blue);
  display: inline-block;
  margin-right: var(--space-xs);
  animation: typing 1.4s infinite ease-in-out;
}

.typing-indicator span:nth-child(1) {
  animation-delay: -0.32s;
}

.typing-indicator span:nth-child(2) {
  animation-delay: -0.16s;
}

@keyframes typing {
  0%, 80%, 100% {
    transform: scale(0.8);
    opacity: 0.5;
  }
  40% {
    transform: scale(1);
    opacity: 1;
  }
}

.chat-input {
  padding: var(--space-lg);
  background: var(--bg-glass);
  backdrop-filter: blur(20px);
  border-top: 1px solid rgba(255, 255, 255, 0.2);
  position: relative;
  z-index: 10;
}

.input-group {
  display: flex;
  gap: var(--space-sm);
  max-width: 1200px;
  margin: 0 auto;
  align-items: flex-end;
}

.message-input {
  flex: 1;
  padding: var(--space-md) var(--space-lg);
  border: 2px solid rgba(255, 255, 255, 0.3);
  border-radius: var(--radius-xl);
  background: var(--bg-overlay);
  color: var(--text-primary);
  font-size: 16px;
  outline: none;
  transition: all 0.3s ease;
  resize: none;
  min-height: 50px;
  max-height: 120px;
  font-family: inherit;
}

.message-input:focus {
  border-color: var(--secondary-blue);
  background: var(--bg-white);
  box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
}

.message-input:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.send-btn {
  padding: var(--space-md) var(--space-xl);
  background: var(--gradient-secondary);
  color: var(--text-white);
  border: none;
  border-radius: var(--radius-xl);
  cursor: pointer;
  font-size: 16px;
  font-weight: 600;
  transition: all 0.3s ease;
  min-width: 80px;
  height: 50px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: var(--shadow-sm);
  white-space: nowrap;
}

.send-btn:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: var(--shadow-lg);
  filter: brightness(1.1);
}

.send-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
  transform: none;
}

/* 滚动条样式 */
.chat-messages::-webkit-scrollbar {
  width: 6px;
}

.chat-messages::-webkit-scrollbar-track {
  background: rgba(255, 255, 255, 0.1);
  border-radius: 3px;
}

.chat-messages::-webkit-scrollbar-thumb {
  background: rgba(255, 255, 255, 0.3);
  border-radius: 3px;
}

.chat-messages::-webkit-scrollbar-thumb:hover {
  background: rgba(255, 255, 255, 0.5);
}

@media (max-width: 768px) {
  .header-content {
    flex-direction: column;
    gap: 10px;
    text-align: center;
  }
  
  .message-content {
    max-width: 85%;
  }
  
  .input-group {
    flex-direction: column;
    gap: 10px;
  }
  
  .send-btn {
    align-self: stretch;
  }
}
</style>