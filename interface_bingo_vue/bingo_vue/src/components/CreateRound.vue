<template>
  <v-container>
    <h2>Criar Nova Rodada</h2>

    <v-alert type="success" v-if="message">{{ message }}</v-alert>
    <v-alert type="error" v-if="errorMessage">{{ errorMessage }}</v-alert>

    <v-form>
      <v-row>
        <v-col cols="12" md="6">
          <v-text-field
            v-model="round.award"
            label="Premiação"
            required
          />
        </v-col>

        <v-col cols="12" md="6">
          <v-select
            v-model="round.markingModeEnum"
            :items="markingModes"
            label="Modo de Marcação"
          />
        </v-col>
      </v-row>

      <v-btn color="grey" @click="$router.go(-1)">
        Voltar
      </v-btn>

      <v-btn color="primary" class="ml-3" @click="save">
        Criar Rodada
      </v-btn>
    </v-form>
  </v-container>
</template>

<script>
import BingoDataService from "@/services/BingoDataService";

export default {
  name: "CreateRound",

  data() {
    return {
      round: {
        award: "",
        markingModeEnum: "",
      },
      message: "",
      errorMessage: "",
      markingModes: ["FULL_CARD","LINE","COLUMN","DIAGONAL","OUTER_FRAME","INNER_FRAME"]
    };
  },

  methods: {
    save() {
      const bingoId = this.$route.params.id;

      BingoDataService.createRound(bingoId, this.round)
        .then(() => {
          this.message = "Rodada criada com sucesso!";
        })
        .catch(e => {
          this.errorMessage = e.response?.data?.message || "Erro ao criar rodada";
        }
      );
    }
  }
};
</script>
