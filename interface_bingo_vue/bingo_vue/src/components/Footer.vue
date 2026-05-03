<template>
  <v-footer class="app-footer">
    <v-col class="text-center" cols="12">
      {{ new Date().getFullYear() }} — UFMS/CPCX/SI
    </v-col>
  </v-footer>
</template>

<script>
export default {
  name: 'AppFooter'
}
</script>

<style scoped>
.app-footer {
  background-color: #2196F3;
  color: white;
  position: fixed;   /* fixa no rodapé */
  bottom: 0;         /* encosta no fim da tela */
  left: 0;           /* começa no canto esquerdo */
  width: 100%;       /* ocupa toda a largura */
  height: 50px;      /* altura opcional */
  display: flex;
  align-items: center;
  justify-content: center;
}
</style>
