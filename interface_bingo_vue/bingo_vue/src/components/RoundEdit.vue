<template>
  <v-container class="pa-4">
    <h2 class="mb-4">Editar Rodada</h2>

    <v-form ref="form" v-model="valid">

      <v-text-field
        v-model="round.award"
        label="Premiação"
        :rules="[v => !!v || 'Informe a premiação']"
        class="mb-4"
      />

      <v-select
        v-model="round.markingModeEnum"
        :items="markingModes"
        label="Modo de Marcação"
        class="mb-4"
      />

      <v-select
        v-model="round.roundStatus"
        :items="statuses"
        label="Status da Rodada"
        class="mb-4"
      />

      <v-btn
        color="success"
        class="mr-3"
        @click="saveRound"
      >
        Salvar
      </v-btn>

      <v-btn color="grey" @click="$router.back()">
        Cancelar
      </v-btn>

    </v-form>
  </v-container>
</template>

<script>
import BingoDataService from "@/services/BingoDataService";

export default {
  name: "RoundEdit",

  data() {
    return {
      valid: false,
      roundId: null,

      round: {
        award: "",
        markingModeEnum: "",
        roundStatus: ""
      },

      markingModes: ["FULL_CARD","LINE","COLUMN","DIAGONAL","OUTER_FRAME","INNER_FRAME"],
      statuses: ["WAITING", "IN_PROGRESS", "COMPLETED"]
    };
  },

  mounted() {
    this.roundId = this.$route.params.roundId;

    // busca o round atual
    BingoDataService.getRound(this.roundId)
      .then(resp => {
        this.round = resp.data;
      })
      .catch(err => console.error(err));
  },

  methods: {
    saveRound() {
      if (!this.$refs.form.validate()) return;

      BingoDataService.updateRound(this.roundId, this.round)
        .then(() => {
          alert("Rodada atualizada com sucesso!");
          this.$router.push(`/bingo/${this.round.bingo.id}/rounds`);
        })
        .catch(err => console.error(err));
    }
  }
};
</script>
