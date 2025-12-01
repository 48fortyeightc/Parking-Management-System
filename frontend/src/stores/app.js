import { defineStore } from 'pinia'

export const useAppStore = defineStore('app', {
  state: () => ({
    currentLotId: null
  }),
  actions: {
    setCurrentLot(id) {
      this.currentLotId = id
    }
  }
})
