import request from "../utils/request";

export const sendWarningEmail = async (companyId, subject, text) => {
  const res = await request.post("/warning/email", {
    companyId,
    subject,
    text,
  });
  return res;
};
