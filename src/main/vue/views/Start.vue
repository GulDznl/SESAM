<template>
  <div class="login-container">
    <h2>Willkommen bei SESAM!</h2>
    <form>
      <label for="email">E-Mail-Adresse</label>
      <input type="email" id="email" required>
      <label for="password">Passwort</label>
      <input type="password" id="password" required>
      <div class="form-button-container">
        <button type="submit">Anmelden</button>
      </div>
    </form>
    <div class="links">
      <div class="register-link">
        <a href="#">Registrieren</a>
      </div>

      <div class="forgot-password-link">
        <a href="#">Passwort vergessen?</a>
      </div>
    </div>
  </div>
</template>


<script>
export default {
  name: "Start"
}
</script>

<style src="./Start.css" scoped>
</style>