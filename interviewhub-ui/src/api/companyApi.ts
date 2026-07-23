import api from "./axios";

export const getCompanies = async () => {
  const response = await api.get("/companies");
  return response.data;
};
export const createCompany = async (company: any) => {
  const response = await api.post("/companies", company);
  return response.data;
};