<template>
    <div  class="fixed-center" style="border-radius: 10px; width: 300px; height: 300px; background-color: #f0f0f0; padding: 10px;">
        <div  style="height:40px; width: 280px; border-bottom-color: black;border-bottom-width: 1px; border-bottom-style: solid; padding: 1px">
            <p class="text-weight-bold text-left" style="font-size: 18px">Zurücksetzung des Passwortes</p>
        </div>
        <div  style="height:40px; width: 280px; padding: 1px">
            <p  style="margin-top: 10px; margin-bottom: 30px; font-size: 13px">Bitte gib deine E-Mail-Adresse ein, um das Passwort deines Kontos per Email zurückzusetzen.</p>
            <q-form
                    @submit="onSubmit"
                    class="q-gutter-md"
            >
                <q-input
                        v-model="email"
                        label="Email"
                        outlined
                        bg-color="white"
                        lazy-rules
                        :rules="nameRules"
                />
                <div>
                    <q-btn class="fixed-bottom-right" style="margin-bottom: 20px; margin-right: 20px;" label="Bestätigen" type="submit" color="primary"/>
                </div>
            </q-form>
        </div>

    </div>

</template>

<script>
export default {
    name: "Forgot"
};
</script>

<style src="./Forgot.scss" scoped>
</style>