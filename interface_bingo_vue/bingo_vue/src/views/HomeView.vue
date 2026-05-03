<template>
  <v-container>
    <div class="home">
      <img :src="logo" alt="Logo" width="300" />
      <h2 class="text-center">Welcome Bingo!</h2>
    </div>
  </v-container>

  <HelloWorld />
</template>

<script>
import { defineComponent } from 'vue';

// Components
// import HelloWorld from '../components/HelloWorld.vue';

import logo from '@/assets/logo_bingo.png'


export default defineComponent({
  name: 'HomeView',

  components: {},
    //HelloWorld,
  
    data(){
      return {
      logo
    }
    }
  });
</script>
