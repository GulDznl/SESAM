<template>
    <div  class="fixed-center" style="max-width: 400px; background-color: #f0f0f0; padding: 10px">
            <p class="text-left" style="font-size: 20px">Zurücksetzung des Passwortes</p>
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
                    <q-btn label="Bestätigen" type="submit" color="primary"/>
                </div>
            </q-form>
    </div>
</template>

<script>
export default {
    name: "Forgot"
};
</script>

<style src="./Forgot.scss" scoped>
</style>