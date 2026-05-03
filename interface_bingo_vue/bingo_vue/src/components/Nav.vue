<template>

  <v-app-bar app color="blue" dark>
    <v-app-bar-nav-icon @click="drawer = !drawer"></v-app-bar-nav-icon>
    <v-toolbar-title>Bingo</v-toolbar-title>
    <v-spacer />

    <v-btn icon="mdi-home" to="/" />
    <v-btn icon="mdi-table-large" to="/bingo" />
    <v-btn icon="mdi-account" to="/users" />
    <v-btn icon="mdi-dots-vertical" to="/about" />
  </v-app-bar>

  <v-navigation-drawer v-model="drawer" temporary>
    <v-list density="compact" nav>
      <v-list-item to="/" prepend-icon="mdi-view-dashboard" title="Home" />
      <v-list-item to="/bingo" prepend-icon="mdi-table-large" title="Bingo" />
      <v-list-item to="/users" prepend-icon="mdi-account" title="Users" />
      <v-list-item to="/about" prepend-icon="mdi-forum" title="About" />
    </v-list>
  </v-navigation-drawer>

</template>

<script>
export default {
  name: 'MainNav',
  data() {
    return {
      drawer: false
    }
  }
}
</script>
