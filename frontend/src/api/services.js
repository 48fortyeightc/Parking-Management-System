import http from './http'

export const parkingApi = {
  listLots: () => http.get('/parking-lots'),
  createLot: (payload) => http.post('/parking-lots', payload),
  updateLot: (id, payload) => http.put(`/parking-lots/${id}`, payload),
  deleteLot: (id) => http.delete(`/parking-lots/${id}`),

  listAreas: (lotId) => http.get('/parking-areas', { params: { lotId } }),
  createArea: (payload) => http.post('/parking-areas', payload),
  updateArea: (id, payload) => http.put(`/parking-areas/${id}`, payload),
  deleteArea: (id) => http.delete(`/parking-areas/${id}`),

  listSpaces: (areaId) => http.get('/parking-spaces', { params: { areaId } }),
  createSpace: (payload) => http.post('/parking-spaces', payload),
  updateSpace: (id, payload) => http.put(`/parking-spaces/${id}`, payload),
  deleteSpace: (id) => http.delete(`/parking-spaces/${id}`)
}

export const vehicleApi = {
  listOwners: () => http.get('/car-owners'),
  createOwner: (payload) => http.post('/car-owners', payload),
  updateOwner: (id, payload) => http.put(`/car-owners/${id}`, payload),
  deleteOwner: (id) => http.delete(`/car-owners/${id}`),

  listVehicles: () => http.get('/vehicles'),
  createVehicle: (payload) => http.post('/vehicles', payload),
  updateVehicle: (id, payload) => http.put(`/vehicles/${id}`, payload),
  deleteVehicle: (id) => http.delete(`/vehicles/${id}`),

  listPasses: (vehicleId) => http.get('/passes', { params: { vehicleId } }),
  createPass: (payload) => http.post('/passes', payload),
  updatePass: (id, payload) => http.put(`/passes/${id}`, payload),
  deletePass: (id) => http.delete(`/passes/${id}`)
}

export const feeApi = {
  listRules: () => http.get('/fee-rules'),
  createRule: (payload) => http.post('/fee-rules', payload),
  updateRule: (id, payload) => http.put(`/fee-rules/${id}`, payload)
}

export const recordApi = {
  listRecords: (status) => http.get('/parking-records', { params: { status } }),
  entry: (payload) => http.post('/parking-records/entry', payload),
  exit: (id, payload) => http.post(`/parking-records/${id}/exit`, payload)
}

export const billingApi = {
  listOrders: () => http.get('/orders'),
  listPayments: () => http.get('/payments'),
  pay: (payload) => http.post('/payments', payload)
}
