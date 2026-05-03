<template>
  <v-container>
    <h1>Lista de Usuários</h1>

    <!-- FILTRO -->
    <v-row class="my-4">
      <v-col cols="12" sm="4">
        <v-select v-model="selectedType" :items="types" label="Filtrar por tipo" clearable />
      </v-col>
    </v-row>

    <!-- TABELA -->
    <v-table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Nome</th>
          <th>Email</th>
          <th>Tipo</th>
          <th>Ações</th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="u in filteredUsers" :key="u.id">
          <td>{{ u.id }}</td>
          <td>{{ u.name }}</td>
          <td>{{ u.email }}</td>
          <td>{{ u.userType }}</td>

          <td>
            <v-btn icon size="small" class="mr-4" @click="openEditDialog(u)">
              <v-icon>mdi-pencil</v-icon>
            </v-btn>

            <v-btn icon size="small" class="mr-4" color="red" @click="deleteUser(u.id)">
              <v-icon>mdi-delete</v-icon>
            </v-btn>
          </td>
        </tr>
      </tbody>
    </v-table>
  </v-container>
</template>

<script>
import UserDataService from "@/services/UserDataService";

export default {
  data() {
    return {
      users: [],
      selectedType: null,
      types: ["ADMINISTRATOR", "SELLER", "PLAYER"]
    }
  },

  computed: {
    filteredUsers() {
      if (!this.selectedType) return this.users;
      return this.users.filter(u => u.userType === this.selectedType);
    }
  },

  async created() {
    try {
      const response = await UserDataService.getAll();
      this.users = response.data;
    } catch (err) {
      console.error("Erro ao carregar usuários", err);
    }
  }
}
</script>
