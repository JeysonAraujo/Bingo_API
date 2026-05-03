<template>
  <v-container>
    <div v-if="currentBingo">
      <h3>Editar Bingo</h3>

      <v-alert type="success" v-if="message">{{ message }}</v-alert>
      <v-alert type="error" v-if="errorMessage">{{ errorMessage }}</v-alert>

      <v-form ref="form">
        <v-row>
          <v-col cols="12" md="6">
            <v-text-field
              v-model="currentBingo.title"
              label="Título"
              required
            />
          </v-col>

  
          <v-col cols="12" md="6">
            <!-- input de data simples; adaptar se usar v-date-picker -->
            <v-text-field
              v-model="dateString"  
              label="Data (YYYY-MM-DD)"
              placeholder="2025-12-25"
            />
          </v-col>

          <v-col cols="12" md="6">
            <v-select
              v-model="currentBingo.bingoStatus"
              :items="bingoStatusList"
              label="Status do Bingo"
              variant="solo"
              density="compact"
            />
          </v-col>

          <v-col cols="12">
            <v-textarea
              v-model="currentBingo.description"
              label="Descrição"
              rows="4"
            />
          </v-col>
        </v-row>

        <v-btn color="orange" @click="$router.go(-1)">
          <v-icon icon="mdi-arrow-left" />
          Voltar
        </v-btn>

        <v-btn color="success" class="ml-3" @click="update">
          Atualizar
        </v-btn>
      </v-form>
    </div>
  </v-container>
</template>

<script>
import BingoDataService from "../services/BingoDataService";

export default {
  name: "BingoGame",
  data() {
    return {
      currentBingo: null,
      message: "",
      errorMessage: "",
      dateString: "",
      bingoStatus:"",

      bingoStatusList: ["WAITING", "IN_PROGRESS", "COMPLETED"]
    };
  },

  methods: {
    getBingo(id) {
      BingoDataService.get(id)
        .then(response => {
          // response.data é o EntityModel/HATEOAS — ajusta conforme retorno
          // se o backend devolve EntityModel com os campos no root, response.data.title funciona.
          this.currentBingo = response.data;
          // se a data vier como ISO string em currentBingo.date, transforma:
          this.dateString = this.currentBingo.date ? this.currentBingo.date : "";
        })
        .catch(e => {
          console.error(e);
          this.errorMessage = "Erro ao carregar bingo";
        });
    },

    buildPayload() {
      // monta o DTO compatível com BingoDto.java
      const payload = {
        title: this.currentBingo.title,
        date: this.dateString || null,
        description: this.currentBingo.description || null,
        // se quiser preservar bingoStatus e adminId:
        bingoStatus: this.currentBingo.bingoStatus || null,
        adminId: this.currentBingo.admin ? this.currentBingo.admin.id : null,
        // roundIds: opcional, se for necessário enviar rounds
      };
      return payload;
    },

    update() {
      const payload = this.buildPayload();
      BingoDataService.update(this.currentBingo.id, payload)
        .then(() => {
          this.message = "Bingo atualizado com sucesso!";
          this.errorMessage = "";
        })
        .catch(e => {
          console.error(e);
          this.message = "";
          this.errorMessage = e.response?.data?.message || "Erro ao atualizar";
        });
    },

    deleteBingo(id) {
      this.bingos = this.bingos.filter(b => b.id !== id)
    }


  },

  mounted() {
    this.getBingo(this.$route.params.id);
  }
};
</script>