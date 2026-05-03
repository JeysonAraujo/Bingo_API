<template>
  <v-container>
    <h3>Lista de Bingo</h3>
    <v-form>
      <v-col cols="12">
        <v-text-field
          v-model="search"
          label="Buscar bingo"
          clearable
          @input="filterBingos"
        />
      </v-col>
    </v-form>

    <v-btn to="/bingo/create" color="green" class="mb-4">
      <v-icon icon="mdi-plus" class="mr-2" />
      Novo Bingo
    </v-btn>

    <v-table density="compact" fixed-header height="300px">
      <thead>
        <tr>
          <th class="text-center" style="font-weight: 700;">Título</th>
          <th class="text-center" style="font-weight: 700;">Status</th>
          <th class="text-center" style="font-weight: 700;">Data</th>
          <th class="text-center" style="font-weight: 700;">Rodadas</th>
          <th class="text-center" style="font-weight: 700;">Ação</th>
        </tr>
      </thead>

  
      <tbody>
        <tr v-for="b in bingos" :key="b.id">
          <td>{{ b.title }}</td>

          <!-- NOVA COLUNA STATUS -->
          <td>{{ b.bingoStatus }}</td>

          <td>{{ b.date }}</td>

          <!-- BOTÃO PARA RODADAS -->
          <td>
            <router-link :to="'/bingo/' + b.id + '/rounds'">
              <v-btn size="small" color="primary" variant="outlined">
                Rodadas
              </v-btn>
            </router-link>
          </td>

          <td>
            <!-- EDITAR -->
            <router-link :to="'/bingo/' + b.id">
              <v-btn 
                icon size="small"
                class="mr-4"
              >
                <v-icon icon="mdi-pencil" />
              </v-btn>
            </router-link>

            <!-- DELETAR COM CONFIRM -->
            <v-btn 
              color="error"
              icon size="small" 
              @click="deleteBingo(b.id)"
            >
              <v-icon icon="mdi-delete" />
            </v-btn>

          </td>

          <td></td>
        </tr>
      </tbody>
    </v-table>
  </v-container>
</template>

<script>
import BingoDataService from "../services/BingoDataService";

export default {
  name: "BingoList",
  data() {
    return {
      bingos: [],
      search: "",
      title: ""
    };
  },
  methods: {
    retrieveBingos() {
      BingoDataService.getAll()
        .then(response => {
          console.log("BINGOS RECEBIDOS:", response.data);
          this.bingos = response.data._embedded.bingos;
        })
        .catch(e => console.log(e));
    },

    // searchBingo() {
    //   if (!this.title) {
    //     this.retrieveBingos();
    //     return;
    //   }

    //   BingoDataService.findByTitle(this.title)
    //     .then((response) => {
    //       this.bingos = response.data;
    //     })
    //     .catch(e => console.log(e));
    // },

    async filterBingos() {
      if (!this.search) {
        this.fetchBingos(); // lista completa
        return;
      }

      try {
        const response = await BingoDataService.searchBingos(this.search);
        this.bingos = response.data;
      } catch (e) {
        console.error(e);
      }
    },

    async fetchBingos() {
      const response = await BingoDataService.getAll();
      this.bingos = response.data._embedded.bingos;
    },

    deleteBingo(id) {
      if (!confirm("Tem certeza que deseja excluir este bingo?")) {
        return;
    }

    BingoDataService.delete(id)
      .then(() => {
        this.bingos = this.bingos.filter(b => b.id !== id);
      })
      .catch(e => console.error("Erro ao excluir bingo", e));
}


  },

  mounted() {
    this.retrieveBingos();
  }
};
</script>
