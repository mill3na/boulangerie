# 🥖 Boulangerie - Gestor de Encomendas Android

Um aplicativo móvel moderno para gestão de encomendas de padaria e confeitaria, desenvolvido em **Kotlin com Jetpack Compose** e **Room Database** para persistência offline segura e intuitiva.

---

## 🎯 Funcionalidades

O app resolve desafios comuns na gestão manual de encomendas, oferecendo:
* ✅ Registro seguro de clientes e pedidos em banco de dados local
* ✅ Controle de pagamentos (marca pedidos como pagos/pendentes)
* ✅ Interface intuitiva e responsiva com Compose
* ✅ Persistência de dados offline com Room Database
* ✅ Operações assíncronas sem travamentos com Coroutines

---

## 🛠️ Tecnologias Utilizadas

O projeto foi construído seguindo as diretrizes e boas práticas modernas de desenvolvimento nativo para o ecossistema Android:

* **Linguagem de Programação:** Kotlin (foco em concorrência segura com Coroutines).
* **Interface de Usuário (UI):** Jetpack Compose (componentes declarativos, reativos e modernos).
* **Banco de Dados Local:** Room Database (camada de abstração sobre o SQLite para persistência offline de dados).
* **Arquitetura:** Separação clara de conceitos utilizando o padrão DAO (Data Access Object) para isolar a lógica de dados da interface gráfica.

---

## 📂 Estrutura do Código-Fonte

O projeto encontra-se organizado no pacote principal `com.boulangerie.app`:

```text
📂 panificadora
 ┣ 📂 data
 ┃ ┣ 📜 Order.kt             # Entidade que define a tabela de encomendas
 ┃ ┣ 📜 OrderDao.kt          # Interface com as operações SQL (Insert, Query, Update)
 ┃ ┗ 📜 AppDatabase.kt       # Classe singleton de inicialização do banco Room
 ┣ 📂 ui
 ┃ ┗ 📜 AddOrderScreen.kt    # Interface visual para cadastro de novas encomendas
 ┗ 📜 MainActivity.kt        # Ponto de entrada do app e amarração de escopos assíncronos

---

## 🚀 Como Rodar Localmente

### ✅ Pré-requisitos

Antes de começar, certifique-se de ter instalado em sua máquina:

* **Android Studio** (versão Hedgehog 2023.1.1 ou superior) — [Download](https://developer.android.com/studio)
* **Java Development Kit (JDK)** 11 ou superior — incluído no Android Studio
* **Android SDK** com API Level 34 (compileSdk) — instalado automaticamente pelo Android Studio
* **Git** — para clonar o repositório (opcional)

### 📋 Passo a Passo

#### 1. **Clonar ou abrir o projeto**

```bash
# Se usar Git:
git clone https://github.com/usuario/boulangerie.git
cd boulangerie

# Ou abrir diretamente no Android Studio:
# File → Open → Selecionar a pasta do projeto
```

#### 2. **Sincronizar Gradle**

Ao abrir o projeto, o Android Studio solicitará a sincronização do Gradle automaticamente. Se isso não acontecer:

```
Android Studio → File → Sync Now
```

Aguarde a conclusão do download das dependências (Room, Compose, etc).

#### 3. **Configurar um dispositivo para execução**

**Opção A: Usar o Emulador Android**
* Abra: `Tools → Device Manager → Create Device`
* Selecione um modelo (ex: Pixel 6) e API Level 34
* Clique em "Start" para iniciar o emulador

**Opção B: Usar um dispositivo físico**
* Conecte um smartphone Android via USB
* Ative o "Modo de Desenvolvedor" (Settings → About → Build number 7x)
* Ative "Depuração USB" (Settings → Developer options)
* O Android Studio detectará o dispositivo automaticamente

#### 4. **Rodar o app**

```
Android Studio → Run → Run 'app'
```

Ou use o atalho: **Shift + F10** (Windows/Linux) ou **Control + R** (Mac)

O app será compilado e instalado no dispositivo/emulador em segundos.

#### 5. **Usar o app**

* Ao abrir, você verá a tela de **cadastro de novas encomendas**
* Preencha os campos:
  - **Nome do Cliente** (obrigatório)
  - **Telefone de Contato** (obrigatório)
  - **Detalhes do Pedido** (ex: "Bolo de chocolate para 20 pessoas")
  - **Pedido Pago?** (checkbox para controlar pagamentos)
* Clique em **"Salvar no Banco de Dados"**
* Uma mensagem de sucesso aparecerá confirmando o cadastro

Os dados são persistidos localmente no SQLite (Room Database) do smartphone, garantindo acesso offline e segurança.

### 🔧 Troubleshooting

| Problema | Solução |
|----------|---------|
| **"Gradle sync failed"** | Clique em `File → Invalidate Caches → Restart` |
| **"Build failed: KSP error"** | Verifique se o JDK é versão 11+. Vá em `File → Project Structure → JDK` |
| **App não aparece no dispositivo** | Verifique se o emulador/device está ativo: `adb devices` no terminal |
| **Erro ao salvar pedido** | Confirme que o Room Compiler foi baixado. Sincronize Gradle novamente |
| **Emulador muito lento** | Use um device com menos RAM na configuração ou um dispositivo físico |

### 📱 Versões Mínimas Suportadas

* **Android Mínimo:** API Level 24 (Android 7.0)
* **Android Alvo:** API Level 34 (Android 14)