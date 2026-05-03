<template>
  <!-- <div class="about">
    <h1>This is an about page</h1>
  </div> -->

  <v-container>
    <div class="about">
      <img :src="logo" alt="Logo" width="300" />
      <p>This is a sample webapp of the web engineering II discipline at UFMS/CPCX/SI</p>
    </div>
  </v-container>
</template>

<script>
import { defineComponent } from "vue";
import logo from '@/assets/logo_bingo.png'

  export default defineComponent({
    name: 'AboutView',

    components: {},
  
    data(){
      return {
      logo
    }
    }
  });
</script>