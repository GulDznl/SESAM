<template>
  <div class="login-container">
    <h2>Willkommen bei SESAM!</h2>
    <form>
      <label for="email">E-Mail-Adresse</label>
      <input type="email" id="email" required>
      <label for="password">Passwort</label>
      <div class="password-container">
        <input type="password" id="password" required>
        <button type="submit" class="submit-button">
          <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="feather feather-arrow-right"><line x1="5" y1="12" x2="19" y2="12"></line><polyline points="12 5 19 12 12 19"></polyline></svg>
        </button>
      </div>
    </form>
    <div class="links">
      <div class="register-link">
        <a href="#">Registrieren</a>
      </div>

      <div class="forgot-password-link">
        <a href="/forgot_password">Passwort vergessen?</a>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "Start"
};
</script>

<style src="./Start.css" scoped>
</style>