<template>
  <v-container>
    <h2>Criar Novo Bingo</h2>

    <v-alert type="success" v-if="message">{{ message }}</v-alert>
    <v-alert type="error" v-if="errorMessage">{{ errorMessage }}</v-alert>

    <v-form>
      <v-row>
        <v-col cols="12" md="6">
          <v-text-field
            v-model="bingo.title"
            label="Título"
            required
          />
        </v-col>

        <v-col cols="12" md="6">
          <v-text-field
            v-model="bingo.date"
            label="Data (YYYY-MM-DD)"
            placeholder="2025-12-25"
          />
        </v-col>

        <v-col cols="12" md="6">
          <v-select
            v-model="bingo.bingoStatus"
            :items="bingoStatusList"
            label="Status do Bingo"
          />
        </v-col>

        <v-col cols="12">
          <v-textarea
            v-model="bingo.description"
            label="Descrição"
            rows="4"
          />
        </v-col>
      </v-row>

      <v-btn color="grey" @click="$router.go(-1)">
        Voltar
      </v-btn>

      <v-btn color="primary" class="ml-3" @click="save">
        Criar Bingo
      </v-btn>
    </v-form>
  </v-container>
</template>

<script>
import BingoDataService from "@/services/BingoDataService";

export default {
  name: "CreateBingo",

  data() {
    return {
      bingo: {
        title: "",
        date: "",
        description: "",
        bingoStatus: "WAITING",
        adminId: 1,
      },
      message: "",
      errorMessage: "",
      bingoStatusList: ["WAITING", "IN_PROGRESS", "COMPLETED"]
    };
  },

  methods: {
    save() {
      BingoDataService.create(this.bingo)
        .then(() => {
          this.message = "Bingo criado com sucesso!";
        })
        .catch(e => {
          this.errorMessage = e.response?.data?.message || "Erro ao criar bingo";
        });
    }
  }
};
</script>
